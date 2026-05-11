function goHome() {
    window.location.href = "index.html";
}

function goLogin() {
    window.location.href = "login.html";
}

function onHome() {
    const path = window.location.pathname;
    return path.endsWith("index.html") || path === "/" || path.endsWith("/");
}
function onAuthPage() {
    return (
        window.location.pathname.includes("login.html") ||
        window.location.pathname.includes("register.html")
    );
}
const loggedIn = localStorage.getItem("userLoggedIn") === "true";
if (onAuthPage() && loggedIn) {
    goHome();
}
if (onHome() && !loggedIn) {
    goLogin();
}

const regBtn = document.getElementById("register-btn");
if (regBtn) {
    regBtn.addEventListener("click", () => {
        const name = document.getElementById("reg-name").value.trim();
        const email = document.getElementById("reg-email").value.trim();
        const password = document.getElementById("reg-password").value.trim();

        if (!name || !email || !password) {
            alert("Please fill in all fields");
            return;
        }
        const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
if (!email.match(emailPattern)) {
    alert("Please enter a valid email format.");
    return;
}


        let users = JSON.parse(localStorage.getItem("users")) || [];

        if (users.some(u => u.email === email)) {
            alert("Email already exists");
            return;
        }

        users.push({ name, email, password });
        localStorage.setItem("users", JSON.stringify(users));

        localStorage.setItem("userLoggedIn", "true");
        localStorage.setItem("currentUser", JSON.stringify({ name, email }));

        goHome();
    });
}
const loginBtn = document.getElementById("login-btn");
if (loginBtn) {
    loginBtn.addEventListener("click", () => {
        const email = document.getElementById("login-email").value.trim();
        const password = document.getElementById("login-password").value.trim();

        if (!email || !password) {
            alert("Enter both email and password");
            return;
        }

        let users = JSON.parse(localStorage.getItem("users")) || [];
        const found = users.find(u => u.email === email && u.password === password);

        if (!found) {
            alert("Invalid email or password");
            return;
        }

        const now = new Date().tolocaleString();
        found.lastLogin = now;

        const updatedUsers = users.map(u =>
            u.email === found.email ? found : u
            );
        localStorage.setItem("users", JSON.stringify(updatedUsers));

        localStorage.setItem("userLoggedIn", "true");
        localStorage.setItem("currentUser", JSON.stringify(found));

        goHome();
    });
}
const logoutBtn = document.getElementById("logout-btn");
if (logoutBtn) {
    logoutBtn.addEventListener("click", () => {
        localStorage.removeItem("userLoggedIn");
        localStorage.removeItem("currentUser");
        goLogin();
    });
}

if (onHome() && loggedIn) {
    const user = JSON.parse(localStorage.getItem("currentUser"));
    const nav = document.querySelector(".nav");
   if (user && nav) {
       
        const container = document.createElement("div");
        container.style.marginLeft = "20px";
        container.style.color = "#b53226";
        container.style.fontWeight = "bold";
        container.style.display = "flex";
        container.style.flexDirection = "column";
       
        const welcome = document.createElement("div");
        welcome.innerText = `Welcome, ${user.email}`;
        container.appendChild(welcome);
       
        if (user.lastLogin) {
            const lastLogin = document.createElement("div");
            lastLogin.style.fontSize = "12px";
            lastLogin.style.color = "#444";
            lastLogin.innerText = `Last login: ${user.lastLogin}`;
            container.appendChild(lastLogin);
         }

        nav.appendChild(container);
    }
}
if (onHome()) {
    const loginLink = document.getElementById("login-link");
    const logoutBtn = document.getElementById("logout-btn");
    if (loggedIn) {
        if (loginLink) loginLink.style.display = "none";
        if (logoutBtn) logoutBtn.style.display = "inline-block";
    } else {
        if (loginLink) loginLink.style.display = "inline-block";
        if (logoutBtn) logoutBtn.style.display = "none";
    }
}

