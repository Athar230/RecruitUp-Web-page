/* ---------------------------
   AUTO-SAVE TEXT FIELDS
---------------------------- */

document.querySelectorAll("[contenteditable]").forEach(el => {
    el.addEventListener("input", () => {
        localStorage.setItem(el.id, el.innerHTML);
    });
});

window.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll("[contenteditable]").forEach(el => {
        const saved = localStorage.getItem(el.id);
        if (saved) el.innerHTML = saved;
    });
});

/* ---------------------------
   SKILL SAVING
---------------------------- */

const skillInputs = ["html", "css", "js", "python", "react"];

document.getElementById("saveSkills").addEventListener("click", () => {
    skillInputs.forEach(skill => {
        const value = document.getElementById(`skill-${skill}`).value;
        localStorage.setItem(`skill-${skill}`, value);
    });
    alert("Skills saved!");
});

window.addEventListener("DOMContentLoaded", () => {
    skillInputs.forEach(skill => {
        const saved = localStorage.getItem(`skill-${skill}`);
        if (saved) document.getElementById(`skill-${skill}`).value = saved;
    });
});

/* ---------------------------
   USER-ADDED PROJECTS
---------------------------- */

const projectForm = document.getElementById("projectForm");
const userProjectsDiv = document.getElementById("userProjects");

projectForm.addEventListener("submit", function(e) {
    e.preventDefault();

    const newProject = {
        title: projTitle.value,
        short: projShort.value,
        full: projFull.value
    };

    const existing = JSON.parse(localStorage.getItem("userProjects")) || [];
    existing.push(newProject);
    localStorage.setItem("userProjects", JSON.stringify(existing));

    displayUserProjects();
    projectForm.reset();
});

function displayUserProjects() {
    const projects = JSON.parse(localStorage.getItem("userProjects")) || [];
    userProjectsDiv.innerHTML = "";

    projects.forEach((proj, index) => {
        userProjectsDiv.innerHTML += `
            <div class="project-card expendable">
                <h3>${proj.title}</h3>
                <p><strong>User Added Project</strong></p>
                <p>${proj.short}</p>
                <p class="description">Click to expand...</p>
                <div class="extra-details">
                    <p>${proj.full}</p>
                </div>
            </div>
        `;
    });

    document.querySelectorAll('.project-card.expendable').forEach(card => {
        card.onclick = () => card.classList.toggle("expanded");
    });
}

displayUserProjects();

/* ---------------------------
   PREVIEW MODE
---------------------------- */

document.getElementById("previewButton").addEventListener("click", () => {
    window.location.href = "profile.html?mode=preview";
});




/*for click expansion function*/
// Expandable project cards (learned from W3Schools + YouTube):
// This lets each project card expand or collapse when clicked by toggling the CSS class.

/*
const expendableCards = document.querySelectorAll('.project-card.expendable');
expendableCards.forEach(function(card){
    card.onclick = function(){
      this.classList.toggle("expanded");
    };
});

// Popup open function (learned from a YouTube tutorial):
// This shows the contact popup when the button is clicked and prevents the link from reloading the page.

const contactBtn = document.getElementById("contact-button");
const contactPopup = document.getElementById("contactPopup");
const closeBtn = document.querySelector(".close-button");

contactBtn.addEventListener("click", function(event) {
    event.preventDefault(); // stops the <a> link behaviour
    contactPopup.style.display = "flex";
});


/*
Popup close functionality (based on a YouTube tutorial):
I followed a tutorial to learn how to hide the popup when the user clicks the X button
and also when they click outside the popup box.
*/ 
// Close when clicking X
/*
closeBtn.addEventListener("click", function() {
    contactPopup.style.display = "none";
});

// Close when clicking outside popup box
window.addEventListener("click", function(e) {
    if (e.target === contactPopup) {
        contactPopup.style.display = "none";
    }
}); 
*/

