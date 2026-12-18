<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Item Form</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
	<div class="auth-card">
		<h2>${empty item ? 'Add Item' : 'Edit Item'}</h2><br>

		<form action="${pageContext.request.contextPath}/items/${empty item ? 'create' : 'update'}" method="post">
			<c:if test="${not empty item}">
				<input type="hidden" name="id" value="${item.id}">
			</c:if>

			<label>Item Name</label>
			<input type="text" name="itemName" value="<c:out value='${item.itemName}'/>" maxlength="100" required>

			<label>Stock Quantity</label>
			<input type="number" name="quantity" value="${item.quantity}" min="0" required>

			<label>Price (&#8377;)</label>
			<input type="number" name="price" value="${item.price}" min="0.01" step="0.01" required>

			<button type="submit" class="btn-primary">Save Item</button>
		</form>

		<p class="auth-footer">
			<a href="${pageContext.request.contextPath}/items/list">Back to Items</a>
		</p>
	</div>
</div>
</body>
</html>