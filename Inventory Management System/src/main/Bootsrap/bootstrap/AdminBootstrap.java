<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
	<div class="auth-card">
		<h2>Something went wrong!</h2><br>
		<div class="error"><c:out value="${error}" /></div>
		<p class="auth-footer"><a href="javascript:history.back()">Go back</a></p>
	</div>
</div>
</body>
</html>