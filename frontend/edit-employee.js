const params = new URLSearchParams(window.location.search);
const email = params.get("email") ;
if (!email) {
  alert("Invalid access");
  window.location.href = "admin.html";
}

fetch( `http://localhost:8080/employees/${email}` )
.then(res => res.json())
.then(  data => {
    const emp = data.data ;
    document.getElementById("email").value = emp.email;
    document.getElementById("name").value = emp.name;
    document.getElementById("phoneNo").value = emp.phoneNo;
    document.getElementById("address").value = emp.address;
    document.getElementById("position").value = emp.position;
});

document.getElementById("editForm").addEventListener("submit" , e =>{
    e.preventDefault();

    const emp = {
    email: email,
    name: name,
    phoneNo: phoneNo.value,
    address: address.value,
    position: position.value
  };

  fetch(`http://localhost:8080/employees/update` , {
    method:"PUT" ,
    headers: {"Content-Type":"application/json"},
    body: JSON.stringify(emp) 
  })
  .then(res => res.json())
  .then( data => {
    if(data.message === "UPDATED"){
        alert("Employee updated") ;
        window.location.href="admin.html";
    }
  });
});
