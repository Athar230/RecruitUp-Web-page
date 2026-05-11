// ================================
// SETUP
// W3Schools: constiables
// ================================

const API_BASE = "http://localhost:8080";

// ================================
// LOAD ALL USERS FROM BACKEND
// W3Schools: getElementById, forEach
// Week 26: fetch() GET request
// ================================

async function loadUsers() {
    try {
        // Week 26 pattern — fetch from backend
        const response = await fetch(API_BASE + "/api/auth/options?full=true");

        if (!response.ok) {
            throw new Error("Failed to fetch users");
        }

        const users = await response.json();

        // W3Schools pattern — hide loading message
        document.getElementById("loadingMessage").style.display = "none";

        // W3Schools pattern — filter array
        const jobseekers = users.filter(function (u) {
            return u.role === "JOBSEEKER";
        });

        const recruiters = users.filter(function (u) {
            return u.role === "RECRUITER";
        });

        // W3Schools pattern — show section and build cards
        if (jobseekers.length > 0) {
            document.getElementById("jobseekerLabel").style.display = "block";
            const jobseekerGrid = document.getElementById("jobseekerGrid");
            jobseekers.forEach(function (user) {
                jobseekerGrid.innerHTML += buildUserCard(user);
            });
        }

        if (recruiters.length > 0) {
            document.getElementById("recruiterLabel").style.display = "block";
            const recruiterGrid = document.getElementById("recruiterGrid");
            recruiters.forEach(function (user) {
                recruiterGrid.innerHTML += buildUserCard(user);
            });
        }

    } catch (error) {
        // W3Schools pattern — show error message
        document.getElementById("loadingMessage").style.display = "none";
        document.getElementById("errorMessage").style.display = "block";
        console.error("Error loading users:", error);
    }
}

// ================================
// BUILD A USER CARD
// W3Schools: innerHTML, ternary operator
// ================================

function buildUserCard(user) {

    let initials = "";
    const hasFirstAndLastName = !!(user?.firstName && user?.lastName);
    // W3Schools pattern — string concatenation
    if (hasFirstAndLastName) {

        initials = user.firstName?.charAt(0) + user.lastName?.charAt(0);

    } else {

        initials = user.name;
    }


    // W3Schools pattern — ternary operator
    const roleClass = user.role === "JOBSEEKER" ?
        "role-jobseeker" : "role-recruiter";
    const roleLabel = user.role === "JOBSEEKER" ?
        "Jobseeker" : "Recruiter";

    // W3Schools pattern — build HTML string
    return (hasFirstAndLastName) ? "<div class='user-card' onclick='selectUser(" +
        user.id + ", \"" + user.role + "\", \"" +
        user.firstName + "\")'>" +
        "<div class='user-avatar'>" + initials + "</div>" +
        "<div class='user-name'>" + user.firstName +
        " " + user.lastName + "</div>" +
        "<span class='user-role " + roleClass + "'>" +
        roleLabel + "</span>" +
        "<div class='user-detail'>" + user.email + "</div>" +
        "</div>" : "<div class='user-card' onclick='selectUser(" +
        user.id + ", \"" + user.role + "\", \"" +
        user.name + "\")'>" +
        "<div class='user-avatar'>" + initials + "</div>" +
        "<div class='user-name'>" + user.name + "</div>" +
        "<span class='user-role " + roleClass + "'>" +
        roleLabel + "</span>" +
        "<div class='user-detail'>" + user.email + "</div>" +
    "</div>";
}

// ================================
// HANDLE USER SELECTION
// W3Schools: localStorage, if/else
// ================================

async function selectUser(userId, role, firstName) {

    // W3Schools pattern — save to localStorage
    localStorage.setItem("userId", userId);
    localStorage.setItem("userRole", role);
    localStorage.setItem("userName", firstName);

    try {

        // Get the token.
        const tokenResponse = await fetch("http://localhost:8080/api/auth/select", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ id: userId })
        });

        if (tokenResponse.ok) {

            const tokenData = await tokenResponse.json();

            // Store token.
            localStorage.setItem("jwt_token", tokenData.token);
            localStorage.setItem("authToken", tokenData.token);
        } else {

            throw new Error(`Server returned: ${tokenResponse.status} on the recruiter search.`);
        }

    } catch (error) {

        console.error("Error loading users:", error);
    }


    // W3Schools pattern — if/else redirect
    if (role === "JOBSEEKER") {
        window.location.href = "profile.html?userId=" + userId + "&token=" + localStorage.getItem('jwt_token');
    } else if (role === "RECRUITER") {
        window.location.href = "browse.html?userId=" + userId + "&token=" + localStorage.getItem('jwt_token');
    }
}

// ================================
// START EVERYTHING
// ================================

loadUsers();
