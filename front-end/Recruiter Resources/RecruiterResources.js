// Multiple functions will need acsess to this
let allResources = [];
let token = localStorage.getItem("jwt_token") || localStorage.getItem("authToken");
let id, bibliography, jobseeker, recruiter, firstName, lastName, nationality, skills, dateOfBirth;

// Session ID information about the user, that should be filled when the user logs in.
let user = {
  id: id,
  displayName: "Bobert",
  email: "bob@sample.com",
  password: "bob_pass",
  bibliography: bibliography,
  jobseeker: jobseeker,
  recruiter: recruiter,
  firstName: firstName,
  lastName: lastName,
  nationality: nationality,
  skills: skills,
  dateOfBirth: dateOfBirth,
  token: token
}

//Login to generate a brearer token
async function login() {

  const loginBtn = document.querySelector('.btn-login');
  const jobseekerRegex = /jobseeker/i;

  try {

    // Fetch for all accounts.
    const usersResponse = await fetch("http://localhost:8080/api/auth/options?full=true");
    const users = await usersResponse.json();

    // Find which of those is the one with the same credentials as 'user'
    const currentUser = users.find(u => u.name === user.displayName);

    if (!currentUser) {

      throw new Error("No account found with current user information.");
    }

    // Update 'user' fields to match the actual user on the backend.
    id = currentUser.id;
    bibliography = currentUser.bibliography;
    jobseeker = jobseekerRegex.test(currentUser.role);
    recruiter = !jobseekerRegex.test(currentUser.role);
    firstName = currentUser.firstName;
    lastName = currentUser.lastName;
    nationality = currentUser.nationality;
    skills = currentUser.skills;
    dateOfBirth = currentUser.dateOfBirth;

    // Get the token.
    const tokenResponse = await fetch("http://localhost:8080/api/auth/select", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ id: id })
    });

    if (tokenResponse.ok) {

      const tokenData = await tokenResponse.json();

      // Store token.
      localStorage.setItem("jwt_token", tokenData.token);
      localStorage.setItem("authToken", tokenData.token); // Override the leaderboard's page token location, just to avoid problems, as this page may use a different token.

      // Visual login confirmation.
      loginBtn.innerText = "Logged In";
      loginBtn.style.backgroundColor = "#28a745";
      loginBtn.style.color = "white";
      loginBtn.disabled = true; // Disable the button to prevent it from being clicked again.
      alert("Login successful.");

    } else {

      throw new Error(`Server returned: ${tokenResponse.status} on the recruiter search.`);
    }

  } catch (error) {

    alert(error);
  }
}

async function loadResources() {

  // Fetch challenges from the database.
  try {

    await login();
    const response = await fetch("http://localhost:8080/challenge", {

      method: "GET",
      headers: getBearer()
    });

    // Handling the success and error messages.
    if (response.ok) {

      const data = await response.json();
      allResources = data;
      writeResources(data);
    } else {

      const errorText = await response.text();
      throw new Error("There was an error fetching data from the server. Please, try again. Error: " + errorText);
    }

  } catch (error) {

    alert(error);
  }
}

window.addEventListener("DOMContentLoaded", loadResources);

function writeResources(resources) {
  const tableBody = document.getElementById("recruiterResources");

  // Remove any left ovcer rows
  tableBody.innerHTML = "";
  const criticalThinkingRegex = /^criticalthinking$/i;

  // Adding resource from the data in the JSON file
  resources.forEach(resource => {

    const site = (resource.site.startsWith("https://")) ? resource.site.slice(8) : resource.site;
    const challengeName = resource.challengeName;
    const companyName = resource.companyName;
    const difficulty = toTitleCase(resource.difficulty);
    const challengeType = (criticalThinkingRegex.test(resource.challengeType)) ? "Critical Thinking": toTitleCase(resource.challengeType);

    const row = document.createElement("tr");

    row.innerHTML = `
      <td><a class ="clicked" target="_blank" href="https://${site}">${challengeName}</a></td>
      <td>${companyName}</td>
      <td>${difficulty}</td>
      <td>${challengeType}</td>`;

    // Begins a 60 minute timer when the user clicks the link. Once the timer is over, the user is considered 'done' with the challenge.
    const link = row.querySelector(".clicked");
    link.addEventListener("click", (e) => {

      startVerificationTimer(challengeName);
    });

    tableBody.appendChild(row);
  });

}

function filterContent() {

  // Store the the user-selected challenge type
  const dropdown = document.getElementById("challengeFilters");
  const selectedCategory = dropdown.value;

  const hiddenDiv = document.getElementById("categoryWrapper");
  const hiddenDropdown = document.getElementById("categoryFilters");

  hiddenDropdown.replaceChildren();

  // Add challenge categories, if the choice is challenges
  if (selectedCategory === "challenge") {
    const options = [
      { text: "Coding", value: "coding" },
      { text: "Interview", value: "interview" },
      { text: "Critical Thinking", value: "critical" }
    ];

    // Adding each option in the dropdown
    options.forEach(option => {
      const element = document.createElement("option", `{value: "${option.value}"}`);
      const elementText = document.createTextNode(`${option.text}`)
      element.appendChild(elementText);
      hiddenDropdown.appendChild(element);
    });

    hiddenDiv.classList.remove("hidden");

    // Add pschometric categories, if the choice is psychometric
  } else if (selectedCategory === "psychometric") {
    const options = [
      { text: "Logical", value: "logical" },
      { text: "Abastract", value: "abstract" },
      { text: "Numerical", value: "numerical" }
    ];

    // Adding each option in the dropdown
    options.forEach(option => {
      const element = document.createElement("option", `{value: "${option.value}"}`);
      const elementText = document.createTextNode(`${option.text}`)
      element.appendChild(elementText);
      hiddenDropdown.appendChild(element);
    });

    hiddenDiv.classList.remove("hidden");

    // Confirms that the hidden dropdown stays hidden if all resources are selected
  } else {
    !hiddenDiv.classList.contains("hidden") && hiddenDiv.classList.add("hidden");

  }

  tableFilter();

}

// Apply the filter to the table element
function tableFilter() {
  const challenges = document.getElementById("challengeFilters").value;
  const type = document.getElementById("categoryFilters").value || null;
  const company = document.getElementById("companyFilters").value;
  const difficulty = document.getElementById("difficultyFilters").value;

  let filtered = [...allResources];

  // If the x filter is not the default ...
  // Recruiter resouces
  if (challenges !== "all") {
    filtered = filtered.filter(item => item.category.toLowerCase() === challenges.toLowerCase());

  }

  // Type. Hidden value is selected, second check ensures its not hidden
  if (type && !document.getElementById("categoryWrapper").classList.contains("hidden")) {
    filtered = filtered.filter(item => item.type.toLowerCase() === type.toLowerCase());

  }

  // Company
  if (company !== "all") {
    filtered = filtered.filter(item => item.company.toLowerCase() === company.toLowerCase());

  }

  // Difficulty
  if (difficulty !== "all") {
    filtered = filtered.filter(item => item.difficulty.toLowerCase() === difficulty.toLowerCase());

  }

  writeResources(filtered);
}

// Open challennge creation screen
function createChallenge() {
  document.getElementById("createChallenge").style.display = "flex";
}

// Close challenge creation screen
function closeChallenge() {
  document.getElementById("createChallenge").style.display = "none";

}

// Adding reosuce to the list of resources after the user clicks submit
document.getElementById("challegeForm").addEventListener("submit", async function (event) {

  // Call-back refered to when the "event", submission, happens.

  // Stop default, page reload behavior from the browser.
  event.preventDefault();

  try {

    // Only allow recruiters to create challenges.
    if (jobseeker) {

      throw new Error("Only recruiters can complete a challenge.");
    }

    const newResource = {
      companyName: document.getElementById("company").value,
      challengeName: document.getElementById("resource").value,
      site: document.getElementById("site").value,
      difficulty: document.getElementById("difficulty").value.toUpperCase(),
      challengeType: document.getElementById("type").value.replace(/\s+/g, "").toUpperCase(),
      author: null
    }

    // Update the local copy of the challenges.
    allResources.push(newResource);

    // Post challenge to the database.
    const response = await fetch("http://localhost:8080/challenge", {
      method: "POST",
      headers: getBearer(),
      body: JSON.stringify(newResource)
    });

    // Handling the success and error messages.
    if (response.ok) {
    } else {

      const errorText = await response.text();
      throw new Error("There was an error uploading your request to the server. Please, try again. Error: " + errorText);
    }

    closeChallenge();

    // Clears form
    this.reset();

  } catch (error) {

    alert(error);
  }
});

// Enum to title-case converter
function toTitleCase(str) {
  return str.replace(/\w\S*/g, text => text.charAt(0).toUpperCase() + text.substring(1).toLowerCase());
}

// Timer function used for challenge completion verification.
function startVerificationTimer(challengeName) {

  setTimeout(() => {

    completeChallenge(challengeName);
  }, 3000);
}

// challengeFinisher POST.
async function completeChallenge(challengeName) {
  try {

    // Only allow jobseekers to complete challenges.
    if (recruiter) {

      throw new Error("Only jobseekers can complete a challenge.");
    }

    // Getting challenge ID.
    const challengeResponse = await fetch(`http://localhost:8080/challenge/findByChallengeName?challengeName=${encodeURIComponent(challengeName)}`, {
      method: "GET",
      headers: getBearer()
    });

    // Error handling: Bad response.
    if (!challengeResponse.ok) {

      throw new Error(`Server returned: ${challengeResponse.status}`);
    }

    const challengeText = await challengeResponse.text();

    // Error handling: Empty response.
    if (!challengeText) {

      throw new Error(`No challenge with such a name (${challengeName}) was found.`);
    }

    // challengeText is an array of all the challenges found.
    const challengeDataList = JSON.parse(challengeText);
    const challengeData = challengeDataList[0];

    // Setting up challengeFinisher payload.
    const newResource = {
      challengeName: challengeName,
      jobseeker: { id: id },
      challenge: { id: challengeData.id }
    }

    // Post challenge to the database.
    const challengeFinisherResponse = await fetch("http://localhost:8080/challengefinisher", {
      method: "POST",
      headers: getBearer(),
      body: JSON.stringify(newResource)
    });

    // Error handling: Bad response.
    if (!challengeFinisherResponse.ok) {

      const errorText = await challengeFinisherResponse.text();
      throw new Error(`Server returned: ${challengeFinisherResponse.status}. Error: ${errorText}`);
    }

  } catch (error) {

    alert(error);
  }
}

// Helper function to avoid typing the same authentication header everytime.
function getBearer() {

  return {
    "Content-Type": "application/json",
    "Authorization": token ? `Bearer ${token}` : ""
  };
}
