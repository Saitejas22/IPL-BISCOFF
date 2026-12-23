function login() {
    let username = document.getElementById("loginUsername").value;
    let password = document.getElementById("loginPassword").value;

    console.log(username, password);

    if (username.trim() === "" || password.trim() === "") {
        if (typeof alert === "function") {
            alert("All fields are required");
        }
        return false;
    }

    if (typeof alert === "function") {
        alert("Login successful");
    }

    return false;
}

function register() {
    let name = document.getElementById("registerName").value;
    let email = document.getElementById("registerEmail").value;
    let username = document.getElementById("registerUsername").value;
    let password = document.getElementById("registerPassword").value;

    console.log(name, email, username, password);

    // Check mandatory fields
    if (
        name.trim() === "" ||
        email.trim() === "" ||
        username.trim() === "" ||
        password.trim() === ""
    ) {
        if (typeof alert === "function") {
            alert("All fields are required");
        }
        return false;
    }

    // Validate email format
    let emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailRegex.test(email)) {
        if (typeof alert === "function") {
            alert("Enter a valid email address");
        }
        return false;
    }

    // Validate username (no special characters)
    let usernameRegex = /^[a-zA-Z0-9]+$/;

    if (!usernameRegex.test(username)) {
        if (typeof alert === "function") {
            alert("Username should not contain special characters");
        }
        return false;
    }

    // Validate password
    let passwordRegex = /^(?=.*[A-Z])(?=.*[0-9]).{8,}$/;

    if (!passwordRegex.test(password)) {
        if (typeof alert === "function") {
            alert("Password must contain at least 8 characters, one uppercase letter and one number");
        }
        return false;
    }

    if (typeof alert === "function") {
        alert("Registration successful");
    }

    return false;
}

module.exports = { login, register };