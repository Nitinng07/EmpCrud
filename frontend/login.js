let api = "http://localhost:8080/employees/login";

document.getElementById("loginForm").addEventListener("submit", function (e) {
  e.preventDefault();
  loginEmp();
});

function loginEmp() {
  const loginData = {
    email: document.getElementById("email").value,
    pass: document.getElementById("pass").value,
  };

  fetch(api, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(loginData),
  })
    .then((res) => res.json())
    .then((data) => {
      if (data.message === "SUCCESS") {
        if (data.message === "SUCCESS") {
          const emp = data.data;
          // storing emp in local storage
          localStorage.setItem("loggedInUser", JSON.stringify(emp));

          if (emp.role === "ADMIN") {
            window.location.href = "admin.html";
          } else {
            window.location.href = "home.html";
          }
        }
      } else if (data.message === "INVALID") {
        alert("Invalid credentials");
        document.getElementById("msg").innerText = "Invalid email or password";
        // later we will use role here
        // localStorage.setItem("user", JSON.stringify(data));
        // window.location.href = "home.html";
      }
    })
    .catch((err) => {
      alert("Something went wrong");
    });
}
