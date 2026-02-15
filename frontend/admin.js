const user = JSON.parse(localStorage.getItem("loggedInUser"));
if (!user || user.role !== "ADMIN") {
  window.location.href = "login.html";
} else {
  document.getElementById("welcome").innerText = "Welcome Admin, " + user.name;
}

// LOGOUT
function logout() {
  fetch("http://localhost:8080/employees/logout", { method: "POST" }).then(
    () => {
      localStorage.removeItem("loggedInUser");
      window.location.href = "/index.html";
    }
  );
}

// FETCH_USERS
let fetchApi = "http://localhost:8080/employees/getAll";
let tb = document.getElementById("userTable");
function fetchUsers() {
  fetch(fetchApi)
    .then((res) => res.json())
    .then((data) => {
      document.getElementById("tableContainer").style.display = "block";

      if (data.message === "SUCCESS") {
        tb.innerHTML = "";

        data.data.forEach((emp) => {
          if (emp.role === "ADMIN") return; // 🚫 skip admins
          tb.innerHTML += `
            <tr>
                <td>${emp.email}</td>
                <td>${emp.name}</td>
                <td>${emp.phoneNo ?? "-"}</td>
                <td>${emp.position ?? "-"}</td>
                <td> 
                    <button onclick="editEmp('${emp.email}')">Edit</button>
                    <button class="danger" onclick="deleteEmp('${
                      emp.email
                    }')">Delete</button> 
                </td>
            </tr>
        `;
        });
        console.log("button clicked");
      }
    })
    .catch((err) => alert("Failed to load employees"));
}

// EDIT_EMP
function editEmp(email) {
  window.location.href = `edit-employee.html?email=${email}`;
}

// DELETE_EMP
function deleteEmp(email) {
  if (!confirm("Are you sure you want to delete this employee?")) return;

  fetch(`http://localhost:8080/employees/${email}`, {
    method: "DELETE",
  })
    .then((res) => res.json())
    .then((data) => {
      if (data.message === "DELETED") {
        alert("Employee deleted");
        fetchUsers();
      }
    });
}

// STATS
const statsApi = "http://localhost:8080/employees/stats";
fetch(statsApi)
  .then((res) => res.json())
  .then((data) => {
    if (data.message === "SUCCESS") {
      const total = data.data.total;
      const emp = data.data.empCount;
      const admin = data.data.adminCount;

      document.getElementById("totalCount").innerText = total;
      document.getElementById("empCount").innerText = emp;
      document.getElementById("adminCount").innerText = admin;

      loadCharts(emp, admin); // 🔥 add this line
    }
  })
  .catch((err) => console.error("Stats load failed", err));

function toggleTeamForm() {
  const section = document.getElementById("teamFormSection");
  section.style.display = section.style.display === "none" ? "block" : "none";
}


// CREATE TEAM
function createTeam() {
  const name = document.getElementById("teamName").value;
  const project = document.getElementById("teamProject").value;
  const tlEmail = document.getElementById("teamTL").value;
  const managerEmail = document.getElementById("teamManager").value;

  fetch("http://localhost:8080/teams", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      name: name,
      project: project,
      tl: { email: tlEmail },
      manager: { email: managerEmail },
    }),
  })
    .then((res) => res.json())
    .then((data) => {
      alert(data.message);

      document.getElementById("teamName").value = "";
      document.getElementById("teamProject").value = "";
      document.getElementById("teamTL").value = "";
      document.getElementById("teamManager").value = "";

      loadTeams();
    })
    .catch(() => alert("Failed to create team"));
}


// LOAD TEAM
function loadTeams() {
  fetch("http://localhost:8080/teams")
    .then((res) => res.json())
    .then((data) => {
      if (data.message === "SUCCESS") {
        const teams = data.data;
        const tbody = document.getElementById("teamTableBody");
        tbody.innerHTML = "";

        teams.forEach((team) => {
          tbody.innerHTML += `
            <tr>
              <td>${team.id}</td>
              <td>${team.name}</td>
              <td>${team.project}</td>
              <td>${team.tl ? team.tl.email : "-"}</td>
              <td>${team.manager ? team.manager.name : "-"}</td>
              <td>${team.members.reduce((a, ele) => (a += 1), 0)}</td>
              <td>
                <button onclick="viewMembers(${team.id})" >View</button>
              </td>
              <td>
                <input type="text" id="member-${
                  team.id
                }" placeholder="Employee Email" />
                <button onclick="addMember(${team.id})">Add</button>
              </td>
          </tr>

          <!-- Hidden row for member list -->
          <tr id="members-row-${team.id}" style="display:none;">
            <td colspan="7">
              <div id="members-${team.id}"></div>
            </td>
          </tr>
          `;
          console.log(team.members.forEach((d) => console.log(d.name)));
        });

        document.getElementById("teamTableSection").style.display = "block";
      }
    })
    .catch(() => alert("Failed to load teams"));
}





// VIEW MEMBERS
function viewMembers(teamId) {
  fetch(`http://localhost:8080/teams/${teamId}`)
    .then((res) => res.json())
    .then((data) => {
      if (data.message === "SUCCESS") {
        const team = data.data;
        const members = team.members;

        const container = document.getElementById(`members-${teamId}`);
        const row = document.getElementById(`members-row-${teamId}`);

        if (!members || members.length === 0) {
          container.innerHTML = "<p>No members in this team. </p>";
        } else {
          let html = "<ol>";
          members.forEach((emp) => {
            html += `<li>${emp.name} (${emp.email})
            <button onclick="removeMember(${teamId},\`${emp.email}\`)">Remove</button>
            </li>
            `;
          });

          html += "</ol>";
          container.innerHTML = html;
        }
        row.style.display = row.style.display === "none" ? "table-row" : "none";
      }
    })
    .catch(() => alert("Failed to load members"));
}


// ADD MEMBER
function addMember(teamId) {
  const email = document.getElementById(`member-${teamId}`).value;

  fetch(`http://localhost:8080/teams/${teamId}/add-member?email=${email}`, {
    method: "POST",
  })
    .then((res) => {
      if (!res.ok) {
        throw new Error("HTTP status " + res.status);
      }
      return res.json();
    })
    .then((data) => {
      alert(data.message);
      loadTeams();
    })
    .catch((err) => {
      console.error("Error:", err);
      alert("Error: " + err.message);
    });
}


// REMOVE MEMBER
let removeMember = (teamId, email) => {
  console.log("func called");

  if (!confirm("Are you sure you want to remove this member?")) {
    return;
  }

  fetch(`http://localhost:8080/teams/${teamId}/remMem?email=${email}`, {
    method: "DELETE"
  })
    .then(res => res.json())
    .then(data => {
      if (data.message === "REMOVED") {
        viewMembers(teamId);
      } else {
        alert("Member not removed");
      }
    })
    .catch(err => alert("Error: " + err));
};



// LOAD_CHARTS
function loadCharts(empCount, adminCount) {
  new Chart(document.getElementById("barChart"), {
    type: "bar",
    data: {
      labels: ["Employees", "Admins"],
      datasets: [
        {
          label: "User Distribution",
          data: [empCount, adminCount],
          backgroundColor: ["#2563eb", "#16a34a"],
        },
      ],
    },
  });

  new Chart(document.getElementById("pieChart"), {
    type: "pie",
    data: {
      labels: ["Employees", "Admins"],
      datasets: [
        {
          data: [empCount, adminCount],
          backgroundColor: ["#2563eb", "#16a34a"],
        },
      ],
    },
  });
}