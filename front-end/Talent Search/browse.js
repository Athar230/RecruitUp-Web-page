const API_BASE = "http://localhost:8080";

const urlParams = new URLSearchParams(window.location.search);
const recruiterId = urlParams.get('userId') || localStorage.getItem('userId');
let token = urlParams.get('token') || localStorage.getItem("jwt_token") || localStorage.getItem("authToken");

function getHeaders() {
    return {
        "Content-Type": "application/json",
        "Authorization": token ? `Bearer ${token}` : ""
    };
}

if (!recruiterId) {
    window.location.href = "index.html";
}

// ================================
// LOAD RECRUITER INFO
// W3Schools: getElementById
// Week 26: fetch()
// ================================

async function loadRecruiterInfo() {
    try {
        // Luis added code:
        // Fetch for all accounts.
        const usersResponse = await fetch("http://localhost:8080/api/auth/options?full=true");
        const users = await usersResponse.json();
        const recruiterRegex = /recruiter/i;
        const recruiter = users.find(u => recruiterRegex.test(u.role));

        if (!recruiter) {

            throw new Error("No recruiter account found in the system.");
        }

        // Recruiters may opt out of first and last names, instead only entering a company name.
        if (recruiter.firstName && recruiter.lastName) {
            document.getElementById('recruiter-name').textContent =
                "Welcome, " + recruiter.firstName + " " +
                recruiter.lastName;

        } else {

            document.getElementById('recruiter-name').textContent =
                "Welcome, " + recruiter.name;
        }


    } catch (error) {
        console.error("Error loading recruiter:", error);
    }
}

// ================================
// LOAD ALL PROFILES
// Week 26: fetch() GET request
// ================================

async function loadAllProfiles() {
    try {
        document.getElementById('filter-degree').value = "";
        document.getElementById('filter-university').value = "";
        document.getElementById('filter-classification').value = "";

        const response = await fetch(API_BASE + "/api/profiles", {
            headers: getHeaders()
        });

        const profiles = await response.json();

        console.log("All profiles:", profiles);
        displayProfiles(profiles);

    } catch (error) {
        console.error("Error loading profiles:", error);
    }
}

// ================================
// LOAD LEADERBOARD
// Redicrects to leaderboards page.
// ================================

async function loadLeaderboard() {
    window.location.href = "../Leaderboard/src/Features/Leaderboard.html";
}

// ================================
// APPLY FILTERS
// W3Schools: get dropdown value
// Week 26: fetch() with dynamic URL
// ================================

async function applyFilters() {
    const degree = document.getElementById('filter-degree').value;
    const university = document.getElementById('filter-university').value;
    const classification = document.getElementById('filter-classification').value;

    try {
        // use let because url value changes ✅
        let url = API_BASE + "/api/profiles";

        if (degree) {
            url = API_BASE + "/api/profiles/degree/" + degree;
        } else if (university) {
            url = API_BASE + "/api/profiles/university/" + university;
        } else if (classification) {
            url = API_BASE + "/api/profiles/classification/" + classification;
        }

        const response = await fetch(url, {
            headers: getHeaders()
        });
        const profiles = await response.json();

        console.log("Filtered profiles:", profiles);
        displayProfiles(profiles);

        document.getElementById('results-count').textContent =
            "Showing " + profiles.length + " graduate(s)";

    } catch (error) {
        console.error("Error filtering:", error);
    }
}

// ================================
// DISPLAY PROFILES
// W3Schools: innerHTML, forEach
// Week 26: fetch() to check saved status
// ================================

async function displayProfiles(profiles) {
    const container = document.getElementById('profiles-container');
    container.innerHTML = "";

    if (profiles.length === 0) {
        container.innerHTML = "<p>No graduates found.</p>";
        document.getElementById('results-count').textContent =
            "No results found";
        return;
    }

    document.getElementById('results-count').textContent =
        "Showing " + profiles.length + " graduate(s)";

    profiles.forEach(async function (profile) {
        const savedResponse = await fetch(
            API_BASE + "/api/saved/check/" +
            recruiterId + "/" + profile.userId, {
            headers: getHeaders()
        });

        const isSaved = await savedResponse.json();

        const saveText = isSaved ? "Unsave" : "Save Profile";
        const saveColor = isSaved ? "background:#555;" : "";


        // Find a user by id in order to get firstName and lastName.
        const userResponse = await fetch(`http://localhost:8080/user/${profile.userId}`, {

            method: "GET",
            headers: getHeaders()
        });

        const user = await userResponse.json();
        const firstName = user.firstName;
        const lastName = user.lastName;


        container.innerHTML +=
            "<div class='project-card'>" +
            "<h3>" + firstName + " " +
            lastName + "</h3>" +
            "<p><strong>" + profile.degree +
            "</strong></p>" +
            "<p>" + profile.university + "</p>" +
            "<p>" + profile.classification + "</p>" +
            "<p>" + (profile.aboutMe || "No about me") +
            "</p>" +
            "<p>🏆 Rank #" +
            (profile.leaderboardRank || "-") + "</p>" +
            "<button class='button' style='" +
            saveColor + "'" +
            // fixed — explicit boolean conversion ✅
            " onclick='toggleSave(" + profile.userId +
            ", " + (isSaved === true) + ")'>" +
            saveText + "</button>" +
            "</div>";
    });
}

// ================================
// SAVE OR UNSAVE A PROFILE
// W3Schools: ternary operator
// Week 26: fetch() POST and DELETE
// ================================

async function toggleSave(jobseekerId, isSaved) {
    console.log("jobseekerId:", jobseekerId);
    console.log("isSaved:", isSaved);
    console.log("typeof isSaved:", typeof isSaved);
    console.log("method:", isSaved ? "DELETE" : "POST");

    try {
        const method = isSaved ? "DELETE" : "POST";

        const response = await fetch(
            API_BASE + "/api/saved/" +
            recruiterId + "/" + jobseekerId, {
            method: method,
            headers: getHeaders()
        });

        console.log("response status:", response.status);

        if (response.ok) {
            alert(isSaved ? "Profile unsaved!" : "Profile saved!");
            loadAllProfiles();
        } else {
            alert("Failed! Status: " + response.status);
        }

    } catch (error) {
        console.error("Error:", error);
    }
}
// ================================
// START EVERYTHING
// ================================

loadRecruiterInfo();
loadAllProfiles();
