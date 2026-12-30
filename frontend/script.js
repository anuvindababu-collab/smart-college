document.getElementById("loginForm").addEventListener("submit", async function (event) {
    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value.trim();

    if (!email || !password) {
        alert("Please enter your email and password.");
        return;
    }

    try {
        const response = await fetch("http://localhost:8080/api/auth/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: email,
                password: password
            })
        });

        const result = await response.json();

        if (response.ok) {
            alert("Login successful! Welcome " + result.name);

            // Save logged-in user information
            localStorage.setItem("userId", result.userId);
            localStorage.setItem("name", result.name);
            localStorage.setItem("email", result.email);
            localStorage.setItem("role", result.role);

            // Temporary redirect
            if (result.role === "ADMIN") {
                window.location.href = "admin-dashboard.html";
            } else if (result.role === "STAFF") {
                window.location.href = "staff-dashboard.html";
            } else {
                window.location.href = "student-dashboard.html";
            }

        } else {
            alert(result);
        }

    } catch (error) {
        console.error("Login error:", error);
        alert("Cannot connect to the server. Make sure Spring Boot is running.");
    }
});