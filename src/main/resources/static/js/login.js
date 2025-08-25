// 🌐 Get the role (STUDENT or TRAINER) from the URL query
const urlParams = new URLSearchParams(window.location.search);
const expectedRole = urlParams.get("role");

// 🎯 Handle Login Form Submission
const loginForm = document.getElementById("loginForm");
if (loginForm) {
  loginForm.addEventListener("submit", handleLogin);
}

function handleLogin(event) {
  event.preventDefault(); // Prevent form reload

  const username = document.getElementById("username").value;
  const password = document.getElementById("password").value;

  // 🔐 Login API call
  fetch("http://localhost:8080/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ userName: username, passWord: password })
  })
    .then(response => response.text())
    .then(data => {
      if (data.includes("logged in")) {
        localStorage.setItem("loggedIn", "true");
        localStorage.setItem("role", expectedRole);

        // Redirect based on role
        if (expectedRole === "TRAINER") {
          window.location.href = "trainer.html";
        } else {
          window.location.href = "course.html";
        }
      } else {
        alert("Incorrect credentials");
      }
    })
    .catch(error => console.error("Login error:", error));
}

// 🚪 Logout: clear session and redirect to role selection
function logout() {
  localStorage.removeItem("loggedIn");
  localStorage.removeItem("role");
  location.href = "index.html";
}

// 🔒 Protect page based on role
function protectPage(expected) {
  if (
    localStorage.getItem("loggedIn") !== "true" ||
    localStorage.getItem("role") !== expected
  ) {
    alert("Unauthorized access. Redirecting...");
    window.location.href = `login.html?role=${expected}`;
  }
}

// ✅ Toggle buttons (Sign Up visible only for STUDENT)
const toggleButtons = document.getElementById("toggleButtons");
if (expectedRole === "STUDENT" && toggleButtons) {
  toggleButtons.style.display = "block";
}

// 🔁 Toggle Form Views
function showSignup() {
  document.getElementById("loginForm").style.display = "none";
  document.getElementById("signupForm").style.display = "block";
}

function showLogin() {
  document.getElementById("signupForm").style.display = "none";
  document.getElementById("loginForm").style.display = "block";
}

// 📝 Handle Signup
const signupForm = document.getElementById("signupForm");
if (signupForm) {
  signupForm.addEventListener("submit", function (e) {
    e.preventDefault();

    const user = {
      userName: document.getElementById("newUsername").value,
      passWord: document.getElementById("newPassword").value
    };

    fetch("http://localhost:8080/signup", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(user)
    })
      .then(res => res.text())
      .then(data => {
        alert(data);
        if (data.includes("success")) {
          showLogin(); // Show login form after signup
        }
      })
      .catch(err => console.error("Signup error:", err));
  });
}
