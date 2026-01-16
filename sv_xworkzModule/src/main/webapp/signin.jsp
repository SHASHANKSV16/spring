<!DOCTYPE html>
<%@ page isELIgnored="false" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html xmlns:c="http://www.w3.org/1999/XSL/Transform">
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
            <form id="signupForm" action="userLogin" method="post">



                <div class="mb-2">
                    <input type="email" id="email" name="email" class="form-control" placeholder="Email">
                    <small class="text-danger" id="emailError"></small>
                </div>



                <div class="mb-2">
                    <input type="password" id="password" name="pwd" class="form-control" placeholder="Password">
                    <small class="text-danger" id="passwordError"></small>
                </div>




                <button type="submit" id="submitBtn" class="btn btn-primary w-100" disabled>
                    Log In
                </button>
                <c:if test="${not empty error}">
                    <div class="alert alert-danger text-center m-3">
                        ${error}
                    </div>
                </c:if>

            </form>

        </div>

    </div>
</div>
<script>
    const fields = {
        email: false,
        password: false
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

    /* EMAIL VALIDATION */
    document.getElementById("email").addEventListener("input", e => {
        const regex = /^[a-zA-Z0-9._%+-]+@gmail\.com$/;
        if (regex.test(e.target.value)) {
            fields.email = true;
            setValid(e.target, "emailError");
        } else {
            fields.email = false;
            setInvalid(e.target, "emailError", "Only @gmail.com email allowed");
        }
        updateSubmit();
    });

    /* PASSWORD VALIDATION */
    document.getElementById("password").addEventListener("input", e => {
        if (e.target.value.length >= 6) {
            fields.password = true;
            setValid(e.target, "passwordError");
        } else {
            fields.password = false;
            setInvalid(e.target, "passwordError", "Password must be at least 6 characters");
        }
        updateSubmit();
    });
</script>



</body>
</html>
