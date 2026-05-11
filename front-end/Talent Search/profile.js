const API_BASE = "http://localhost:8080";

const urlParams = new URLSearchParams(window.location.search);
const userId = urlParams.get('userId');
let token = urlParams.get('token') || localStorage.getItem("jwt_token") || localStorage.getItem("authToken");

if (!userId) {
    window.location.href = "index.html";
}

console.log("Loading profile for user ID:", userId);

function getHeaders() {
    return {
        "Content-Type": "application/json",
        "Authorization": token ? `Bearer ${token}` : ""
    };
}

// ================================
// LOAD ALL DATA AT ONCE
// Week 26: fetch() GET requests
// ================================

async function init() {
    try {
        const responses = await Promise.all([
            fetch(API_BASE + "/api/profiles/" + userId, {
                headers: getHeaders()
            }),
            fetch(API_BASE + "/api/contactinfo/user/" + userId, {
                headers: getHeaders()
            }),
            fetch(API_BASE + "/api/userskills/user/" + userId, {
                headers: getHeaders()
            }),
            fetch(API_BASE + "/api/projects/user/" + userId, {
                headers: getHeaders()
            }),
            fetch(API_BASE + "/api/workexperience/user/" + userId, {
                headers: getHeaders()
            })
        ]);

        const profile = await responses[0].json();
        const contactInfo = await responses[1].json();
        const skills = await responses[2].json();
        const projects = await responses[3].json();
        const workExp = await responses[4].json();

        console.log("Profile:", profile);
        console.log("Contact Info:", contactInfo);
        console.log("Skills:", skills);
        console.log("Projects:", projects);
        console.log("Work Experience:", workExp);

        displayProfile(profile);
        displayContactInfo(contactInfo);
        displaySkills(skills);
        displayProjects(projects);
        displayWorkExperience(workExp);
        loadAllSkills();

    } catch (error) {
        console.error("Error loading page:", error);
        alert("Could not load profile. Is Spring Boot running?");
    }
}

// ================================
// DISPLAY PROFILE
// W3Schools: getElementById, textContent
// ================================

function displayProfile(profile) {
    document.getElementById('profile-name').textContent =
        profile.user.firstName + ' ' + profile.user.lastName;

    document.getElementById('profile-degree').textContent =
        profile.degree;

    document.getElementById('profile-university').textContent =
        profile.university;

    document.getElementById('profile-classification').textContent =
        profile.classification;

    document.getElementById('profile-about').textContent =
        profile.aboutMe || "No about me yet";

    document.getElementById('profile-rank').textContent =
        profile.leaderboardRank || "-";

    document.getElementById('about-input').value =
        profile.aboutMe || "";

    // load image from database if it exists
    if (profile.profileImageUrl) {
        document.getElementById('profile-image').src =
            API_BASE + "/" + profile.profileImageUrl;
    }
}

// ================================
// DISPLAY CONTACT INFO
// W3Schools: getElementById, textContent
// ================================

function displayContactInfo(contactInfo) {
    document.getElementById('profile-phone').textContent =
        "Mobile: " + (contactInfo.phone || "No phone added");
    document.getElementById('profile-linkedin').textContent =
        "Linkedin: " + (contactInfo.linkedinUrl || "No LinkedIn added");

    document.getElementById('linkedin-input').value =
        contactInfo.linkedinUrl || "";
}

// ================================
// DISPLAY SKILLS
// W3Schools: innerHTML, forEach
// ================================

function displaySkills(skills) {
    const container = document.getElementById('skills-container');
    container.innerHTML = "";

    skills.forEach(function (skill) {
        container.innerHTML +=
            "<div class='skills'>" +
            "<h2>" + skill.skill.skillName + "</h2>" +
            "<div class='progress-bar'>" +
            "<div class='html' style='width:" +
            skill.proficiencyPercentage + "%'>" +
            "<span>" + skill.proficiencyPercentage +
            "%</span>" +
            "</div>" +
            "</div>" +
            "<button class='button' " +
            "onclick='deleteSkill(" + skill.skillId + ")'>" +
            "Remove</button>" +
            "</div>";
    });
}

// ================================
// DISPLAY PROJECTS
// W3Schools: innerHTML, forEach
// ================================

function displayProjects(projects) {
    const container = document.getElementById('projects-container');
    container.innerHTML = "";

    projects.forEach(function (project) {
        container.innerHTML +=
            "<div class='project-card'>" +
            "<h3>" + project.title + "</h3>" +
            "<p><strong>" + project.projectType +
            "</strong></p>" +
            "<p>" + project.description + "</p>" +
            "<p><strong>Grade: </strong>" +
            (project.grade || "Not graded yet") + "</p>" +
            "</div>";
    });
}

// ================================
// DISPLAY WORK EXPERIENCE
// W3Schools: innerHTML, forEach, ternary
// ================================

function displayWorkExperience(workExp) {
    const container = document.getElementById('work-container');
    container.innerHTML = "";

    workExp.forEach(function (work) {
        container.innerHTML +=
            "<div class='project-card'>" +
            "<h3>" + work.jobTitle + "</h3>" +
            "<p><strong>" + work.company + "</strong></p>" +
            "<p>" + work.startDate + " to " +
            (work.endDate || "Present") + "</p>" +
            "<p>" + work.description + "</p>" +
            "<button class='button' " +
            "onclick='deleteWorkExperience(" +
            work.experienceId + ")'>" +
            "Delete</button>" +
            "</div>";
    });
}

// ================================
// LOAD ALL SKILLS FOR DROPDOWN
// Week 26: fetch() GET request
// W3Schools: innerHTML to build options
// ================================

async function loadAllSkills() {
    try {
        const response = await fetch(API_BASE + "/api/skills", {
            headers: getHeaders()
        });
        const skills = await response.json();

        const select = document.getElementById('skill-select');

        skills.forEach(function (skill) {
            select.innerHTML +=
                "<option value='" + skill.skillId + "'>" +
                skill.skillName + "</option>";
        });

    } catch (error) {
        console.error("Error loading skills:", error);
    }
}

// ================================
// ADD SKILL
// W3Schools: getElementById value
// Week 26: fetch() POST request
// ================================

async function addSkill() {
    const skillId = document.getElementById('skill-select').value;
    const proficiency = document.getElementById('skill-proficiency').value;

    if (!skillId || !proficiency) {
        alert("Please select a skill and enter a proficiency!");
        return;
    }

    try {
        const response = await fetch(
            API_BASE + "/api/userskills/" + userId +
            "/" + skillId + "/" + proficiency, {
            method: "POST",
            headers: getHeaders()
        });

        if (response.ok) {
            alert("Skill added!");
            document.getElementById('skill-select').value = "";
            document.getElementById('skill-proficiency').value = "";

            const newResponse = await fetch(
                API_BASE + "/api/userskills/user/" + userId, {
                headers: getHeaders()
            }
            );
            const updatedSkills = await newResponse.json();
            displaySkills(updatedSkills);

        } else if (response.status === 409) {
            alert("You already have this skill!");
        } else {
            alert("Failed to add skill.");
        }

    } catch (error) {
        console.error("Error adding skill:", error);
    }
}

// ================================
// DELETE SKILL
// Week 26: fetch() DELETE request
// ================================

async function deleteSkill(skillId) {
    if (!confirm("Remove this skill?")) {
        return;
    }

    try {
        const response = await fetch(
            API_BASE + "/api/userskills/" + userId +
            "/" + skillId, {
            method: "DELETE", 
            headers: getHeaders()
        });

        if (response.ok) {
            alert("Skill removed!");
            const newResponse = await fetch(
                API_BASE + "/api/userskills/user/" + userId, {
            headers: getHeaders()
        }
            );
            const updatedSkills = await newResponse.json();
            displaySkills(updatedSkills);
        }

    } catch (error) {
        console.error("Error deleting skill:", error);
    }
}

// ================================
// SAVE ABOUT ME
// W3Schools: getElementById value
// Week 26: fetch() PUT request
// ================================

async function saveAboutMe() {
    const aboutMe = document.getElementById('about-input').value;

    try {
        const getResponse = await fetch(
            API_BASE + "/api/profiles/" + userId, {
            headers: getHeaders()
        }
        );
        const profile = await getResponse.json();

        profile.aboutMe = aboutMe;

        const response = await fetch(
            API_BASE + "/api/profiles/" + userId, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
                "Authorization": token ? `Bearer ${token}` : ""
            },
            body: JSON.stringify(profile)
        });

        if (response.ok) {
            document.getElementById('profile-about')
                .textContent = aboutMe;
            alert("About Me saved!");
        } else {
            alert("Failed to save.");
        }

    } catch (error) {
        console.error("Error saving about me:", error);
    }
}

// ================================
// SAVE LINKEDIN
// W3Schools: getElementById value
// Week 26: fetch() PUT request
// ================================

async function saveLinkedIn() {
    const linkedinUrl = document.getElementById('linkedin-input').value;

    try {
        const getResponse = await fetch(
            API_BASE + "/api/contactinfo/user/" + userId, {
            headers: getHeaders()
        }
        );
        const contactInfo = await getResponse.json();

        contactInfo.linkedinUrl = linkedinUrl;

        const response = await fetch(
            API_BASE + "/api/contactinfo/user/" + userId, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
                "Authorization": token ? `Bearer ${token}` : ""
            },
            body: JSON.stringify(contactInfo)
        });

        if (response.ok) {
            document.getElementById('profile-linkedin')
                .textContent = "🔗 " + linkedinUrl;
            alert("LinkedIn saved!");
        } else {
            alert("Failed to save.");
        }

    } catch (error) {
        console.error("Error saving LinkedIn:", error);
    }
}

// ================================
// ADD WORK EXPERIENCE
// W3Schools: getElementById values
// Week 26: fetch() POST request
// ================================

async function addWorkExperience() {
    const jobTitle = document.getElementById('work-jobtitle').value;
    const company = document.getElementById('work-company').value;
    const startDate = document.getElementById('work-startdate').value;
    const endDate = document.getElementById('work-enddate').value;
    const description = document.getElementById('work-description').value;

    if (!jobTitle || !company || !startDate || !description) {
        alert("Please fill in all required fields!");
        return;
    }

    const workExp = {
        user: { userId: userId },
        jobTitle: jobTitle,
        company: company,
        startDate: startDate,
        endDate: endDate || null,
        description: description
    };

    try {
        const response = await fetch(
            API_BASE + "/api/workexperience", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": token ? `Bearer ${token}` : ""
            },
            body: JSON.stringify(workExp)
        });

        if (response.ok) {
            alert("Work experience added!");
            document.getElementById('work-jobtitle').value = "";
            document.getElementById('work-company').value = "";
            document.getElementById('work-startdate').value = "";
            document.getElementById('work-enddate').value = "";
            document.getElementById('work-description').value = "";

            const newResponse = await fetch(
                API_BASE + "/api/workexperience/user/" + userId, {
            headers: getHeaders()
        }
            );
            const updatedWorkExp = await newResponse.json();
            displayWorkExperience(updatedWorkExp);

        } else {
            alert("Failed to add work experience.");
        }

    } catch (error) {
        console.error("Error adding work experience:", error);
    }
}

// ================================
// DELETE WORK EXPERIENCE
// Week 26: fetch() DELETE request
// ================================

async function deleteWorkExperience(experienceId) {
    if (!confirm("Delete this work experience?")) {
        return;
    }

    try {
        const response = await fetch(
            API_BASE + "/api/workexperience/" + experienceId, {
            method: "DELETE",
            headers: getHeaders()
        });

        if (response.ok) {
            alert("Work experience deleted!");
            const newResponse = await fetch(
                API_BASE + "/api/workexperience/user/" + userId, {
            headers: getHeaders()
        }
            );
            const updatedWorkExp = await newResponse.json();
            displayWorkExperience(updatedWorkExp);

        } else {
            alert("Failed to delete.");
        }

    } catch (error) {
        console.error("Error deleting:", error);
    }
}

// ================================
// UPLOAD IMAGE
// W3Schools: file input, FormData
// Week 26: fetch() POST request
// ================================

async function uploadImage() {
    const fileInput = document.getElementById('image-upload');
    const file = fileInput.files[0];

    if (!file) {
        alert("Please select an image!");
        return;
    }

    // FormData packages the file so fetch() can send it
    const formData = new FormData();
    formData.append("file", file);

    try {
        const response = await fetch(
            API_BASE + "/api/profiles/" + userId + "/upload", {
            method: "POST",
            body: formData,
            headers: getHeaders()
        });

        if (response.ok) {
            // get file path returned from backend
            const filePath = await response.text();

            // update image on page immediately
            document.getElementById('profile-image').src =
                API_BASE + "/" + filePath;

            alert("Profile photo updated!");
            console.log("Image saved to:", filePath);

        } else {
            alert("Failed to upload image.");
        }

    } catch (error) {
        console.error("Error uploading image:", error);
    }
}

// ================================
// START EVERYTHING
// ================================

init();

/*
Summary of the style used:

const        → Week 26 style for fetch responses
async/await  → Week 26 style for fetch calls
forEach      → W3Schools style for loops
innerHTML    → W3Schools style for building HTML
getElementById → W3Schools style for finding elements
alert()      → W3Schools style for messages
confirm()    → W3Schools style for confirmations
*/