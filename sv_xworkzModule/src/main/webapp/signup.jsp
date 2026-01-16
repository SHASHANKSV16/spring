<!DOCTYPE html>

<%@ page isELIgnored="false" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Home</title>

    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        html, body {
            height: 100%;
            margin: 0;
            overflow: hidden; /* stop page scrolling */
        }

        .navbar-brand {
            font-weight: bold;
            font-size: 22px;
        }

        .main-section {
            height: calc(100vh - 70px);
        }

        .image-section {
            height: 100%;
        }

        .image-section img {
            width: 100%;
            height: 100%;
            object-fit: cover;
        }

        .form-section {
            height: 100%;
            padding: 20px;
            background-color: #f8f9fa;
            overflow-y: auto; /* form scroll only */
        }
    </style>
</head>

<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-light bg-light shadow-sm px-4">
    <a class="navbar-brand" href="#">
        <img src="https://x-workz.com/Logo.png" height="50" width="90" alt="Logo">
    </a>

    <div class="ms-auto">
        <a href="signup" class="btn btn-outline-primary me-2">Sign Up</a>
        <a href="signin" class="btn btn-outline-primary">Sign In</a>
    </div>
</nav>

<!-- MAIN CONTENT -->
<div class="container-fluid main-section">
    <div class="row h-100 g-0">

        <!-- LEFT: IMAGE (70%) -->
        <div class="col-md-8 col-lg-9 image-section">
            <img src="https://images.unsplash.com/photo-1522202176988-66273c2fd55f"
                 alt="Background Image">
        </div>

        <!-- RIGHT: FORM (30%) -->
        <div class="col-md-4 col-lg-3 form-section">
            <h4 class="mb-3 text-center">Create Account</h4>

            <!-- FORM -->
            <form id="signupForm" action="userRegister" method="post">

                <div class="mb-2">
                    <input type="text" id="name" name="name" class="form-control" placeholder="Full Name">
                    <small class="text-danger" id="nameError"></small>
                </div>

                <div class="mb-2">
                    <input type="email" id="email" name="email" class="form-control" placeholder="Email">
                    <small class="text-danger" id="emailError"></small>
                </div>

                <div class="mb-2">
                    <input type="tel" id="phone" name="phone" class="form-control" placeholder="Phone Number">
                    <small class="text-danger" id="phoneError"></small>
                </div>

                <div class="mb-2">
                    <input type="number" id="age" name="age" class="form-control" placeholder="Age">
                    <small class="text-danger" id="ageError"></small>
                </div>

                <div class="mb-2">
                    <select id="gender" name="gender" class="form-select">
                        <option value="">Select Gender</option>
                        <option>Male</option>
                        <option>Female</option>
                        <option>Other</option>
                    </select>
                    <small class="text-danger" id="genderError"></small>
                </div>

                <div class="mb-2">
                    <textarea id="address" name="address" class="form-control" rows="2" placeholder="Address"></textarea>
                    <small class="text-danger" id="addressError"></small>
                </div>

                <div class="mb-2">
                    <input type="password" id="password" name="password" class="form-control" placeholder="Password">
                    <small class="text-danger" id="passwordError"></small>
                </div>

                <div class="mb-3">
                    <input type="password" id="confirmPassword" name="confirmPassword" class="form-control" placeholder="Confirm Password">
                    <small class="text-danger" id="confirmPasswordError"></small>
                </div>

                <button type="submit" id="submitBtn" class="btn btn-primary w-100" disabled>
                    Sign Up
                </button>

            </form>

        </div>

    </div>
</div>
<script>
    const fields = {
        name: false,
        email: false,
        phone: false,
        age: false,
        gender: false,
        address: false,
        password: false,
        confirmPassword: false
    };

    function updateSubmit() {
        document.getElementById("submitBtn").disabled =
            !Object.values(fields).every(v => v === true);
    }

    function setValid(input, errorId) {
        input.classList.remove("is-invalid");
        input.classList.add("is-valid");
        document.getElementById(errorId).innerText = "";
    }

    function setInvalid(input, errorId, msg) {
        input.classList.remove("is-valid");
        input.classList.add("is-invalid");
        document.getElementById(errorId).innerText = msg;
    }

    /* NAME */
    document.getElementById("name").addEventListener("input", e => {
        if (e.target.value.length > 2) {
            fields.name = true;
            setValid(e.target, "nameError");
        } else {
            fields.name = false;
            setInvalid(e.target, "nameError", "Name must be more than 2 characters");
        }
        updateSubmit();
    });

    /* EMAIL */
    document.getElementById("email").addEventListener("input", e => {
        const regex = /^[a-zA-Z0-9._%+-]+@gmail\.com$/;
        if (regex.test(e.target.value)) {
            fields.email = true;
            setValid(e.target, "emailError");
        } else {
            fields.email = false;
            setInvalid(e.target, "emailError", "Only @gmail.com allowed");
        }
        updateSubmit();
    });

    /* PHONE */
    document.getElementById("phone").addEventListener("input", e => {
        const regex = /^[6-9]\d{9}$/;
        if (regex.test(e.target.value)) {
            fields.phone = true;
            setValid(e.target, "phoneError");
        } else {
            fields.phone = false;
            setInvalid(e.target, "phoneError", "Number must start with 6-9 & be 10 digits");
        }
        updateSubmit();
    });

    /* AGE */
    document.getElementById("age").addEventListener("input", e => {
        if (e.target.value >= 18) {
            fields.age = true;
            setValid(e.target, "ageError");
        } else {
            fields.age = false;
            setInvalid(e.target, "ageError", "Age must be 18 or above");
        }
        updateSubmit();
    });

    /* GENDER */
    document.getElementById("gender").addEventListener("change", e => {
        if (e.target.value !== "") {
            fields.gender = true;
            setValid(e.target, "genderError");
        } else {
            fields.gender = false;
            setInvalid(e.target, "genderError", "Please select gender");
        }
        updateSubmit();
    });

    /* ADDRESS */
    document.getElementById("address").addEventListener("input", e => {
        if (e.target.value.trim().length > 5) {
            fields.address = true;
            setValid(e.target, "addressError");
        } else {
            fields.address = false;
            setInvalid(e.target, "addressError", "Address too short");
        }
        updateSubmit();
    });

    /* PASSWORD + CONFIRM */
    function validatePassword() {
        const pwd = document.getElementById("password");
        const cpwd = document.getElementById("confirmPassword");

        if (pwd.value.length < 6) {
            fields.password = false;
            setInvalid(pwd, "passwordError", "Password min 6 chars");
        } else {
            fields.password = true;
            setValid(pwd, "passwordError");
        }

        if (pwd.value === cpwd.value && cpwd.value !== "") {
            fields.confirmPassword = true;
            setValid(cpwd, "confirmPasswordError");
        } else {
            fields.confirmPassword = false;
            setInvalid(cpwd, "confirmPasswordError", "Passwords do not match");
        }
        updateSubmit();
    }

    document.getElementById("password").addEventListener("input", validatePassword);
    document.getElementById("confirmPassword").addEventListener("input", validatePassword);
</script>


</body>
</html>
