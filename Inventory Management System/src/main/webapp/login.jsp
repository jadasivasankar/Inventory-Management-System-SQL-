<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
	<div class="auth-card">
		<h2>Inventory Login</h2>
		<p class="subtitle">Welcome back</p>

		<c:if test="${param.registered == '1'}">
			<div class="success">Registration successful. Please login.</div>
		</c:if>
		<c:if test="${not empty error}">
			<div class="error"><c:out value="${error}" /></div>
		</c:if>

		<form action="${pageContext.request.contextPath}/login" method="post">
			<label>Email Address</label>
			<input type="email" name="email" placeholder="Enter email address" required>

			<label>Password</label>
			<input type="password" name="password" placeholder="Enter password" required>

			<button type="submit" class="btn-primary">Login</button>
		</form>

		<p class="auth-footer">
			Don't have an account?
			<a href="${pageContext.request.contextPath}/register.jsp">Register here</a>
		</p>
	</div>
</div>
</body>
</html>