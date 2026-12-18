<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
	<div class="auth-card">
		<h2>Create Account</h2>
		<p class="subtitle">Join our Inventory Management Portal</p>

		<c:if test="${not empty error}">
			<div class="error"><c:out value="${error}" /></div>
		</c:if>

		<form action="${pageContext.request.contextPath}/register" method="post">
			<label>Full Name</label>
			<input type="text" name="fullname" placeholder="Enter full name" minlength="3" maxlength="100" required>

			<label>Email Address</label>
			<input type="email" name="email" placeholder="Enter email address" maxlength="100" required>

			<label>Password</label>
			<input type="password" name="password" placeholder="Enter password" minlength="8" required>

			<label>Contact</label>
			<input type="tel" name="contact" placeholder="Enter contact number" pattern="[6-9][0-9]{9}" required>

			<button type="submit" class="btn-primary">Register</button>
		</form>

		<p class="auth-footer">
			Already registered?
			<a href="${pageContext.request.contextPath}/login.jsp">Login</a>
		</p>
	</div>
</div>
</body>
</html>