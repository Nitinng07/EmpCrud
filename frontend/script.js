let api = "http://localhost:8080/employees";
let regForm = document.getElementById("regForm");
if (regForm) {
  regForm.addEventListener("submit", function (e) {
    e.preventDefault();
    addEmp();
  });
}

function addEmp() {
  const userData = {
    name: document.getElementById("name").value,
    email: document.getElementById("email").value,
    phoneNo: Number(document.getElementById("phone").value),
    position: document.getElementById("pos").value,
    address: document.getElementById("address").value,
    pass: document.getElementById("pass").value,
  };

  fetch(api, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(userData),
  })
    .then((res) => res.json())
    .then((data) => {
      if (data.message === "EMAIL_EXISTS") {
        alert("Email already registered");
      } else {
        window.location.href = "home.html"; // redirect AFTER success
      }
    })
    .catch((err) => {
      console.error("Server Error:", err);
      alert("Something went wrong");
    });
}
