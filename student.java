
document.getElementById("studentForm")
.addEventListener("submit", function(event) {

    event.preventDefault();

    let name = document.getElementById("name").value;
    let email = document.getElementById("email").value;
    let phone = document.getElementById("phone").value;
    let course = document.getElementById("course").value;

    let message = document.getElementById("message");

    if (name === "" || email === "" ||
        phone === "" || course === "") {

        message.style.color = "red";
        message.innerHTML = "Please fill all the fields!";

    } else {

        message.style.color = "green";
        message.innerHTML = "Registration Successful!";

        document.getElementById("studentForm").reset();
    }

});
