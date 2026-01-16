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
            overflow: hidden;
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

        .welcome-box {
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
            background: rgba(255, 255, 255, 0.85);
            padding: 40px 60px;
            border-radius: 10px;
            text-align: center;
        }
    </style>
</head>

<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-light bg-light shadow-sm px-4">
    <a class="navbar-brand" href="#">
        <img src="https://x-workz.com/Logo.png" height="50" width="90" alt="Logo">
    </a>

    <!-- RIGHT SIDE -->
    <div class="ms-auto d-flex align-items-center">
        <span class="me-3 fw-semibold">
            Hi ${dto.name}
        </span>
        <a href="signup" class="btn btn-outline-danger btn-sm">
            Logout
        </a>
    </div>
</nav>

<!-- MAIN CONTENT -->
<div class="container-fluid main-section p-0">
    <div class="image-section position-relative">
        <img src="https://images.unsplash.com/photo-1522202176988-66273c2fd55f"
             alt="Background Image">

        <!-- CENTER WELCOME BOX -->
        <div class="welcome-box shadow">
            <h2>Welcome, ${dto.name} 👋</h2>
            <p class="mt-2">You have successfully logged in.</p>
        </div>
    </div>
</div>

</body>
</html>
