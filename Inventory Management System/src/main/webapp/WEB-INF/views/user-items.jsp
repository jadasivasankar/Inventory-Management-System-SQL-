<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Available Items</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="user-page">
	<header class="topbar">
		<div>
			<h2>Inventory Items</h2>
			<span>Welcome, <c:out value="${sessionScope.fullname}" /></span>
		</div>
		<form action="${pageContext.request.contextPath}/logout" method="post">
			<button type="submit" class="delete-btn">Logout</button>
		</form>
	</header>

	<div class="content-card">
		<div class="table-wrapper">
			<table>
				<thead>
					<tr><th>Item Name</th><th>Stock</th><th>Price (&#8377;)</th><th>Availability</th></tr>
				</thead>
				<tbody>
					<c:forEach var="i" items="${items}">
						<tr>
							<td><c:out value="${i.itemName}" /></td>
							<td>${i.quantity}</td>
							<td>${i.price}</td>
							<td><span class="badge ${i.quantity == 0 ? 'out' : (i.quantity < 10 ? 'low' : 'ok')}">${i.availability}</span></td>
						</tr>
					</c:forEach>
					<c:if test="${empty items}">
						<tr><td colspan="4">No items found.</td></tr>
					</c:if>
				</tbody>
			</table>
		</div>
	</div>
</div>
</body>
</html>