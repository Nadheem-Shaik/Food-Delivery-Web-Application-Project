<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="register.css">
</head>
<body>

<div class="register-container">
    <h2>Create Account</h2>

    <form action="registerServlet" method="post">
        <input type="text" name="name" placeholder="Full Name" required>

        <input type="email" name="email" placeholder="Email Address" required>

        <input type="tel" name="phoneNumber" placeholder="Mobile Number" required>

        <input type="password" name="password" placeholder="Password" required>

        <textarea name="address" placeholder="Delivery Address" rows="3" required></textarea>

        <button type="submit">Sign Up</button>

        <p class="login-link">
            Already have an account?
            <a href="login.jsp">Login</a>
        </p>
    </form>
    
</div>
</body>
</html>