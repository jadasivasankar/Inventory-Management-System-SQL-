<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Items</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="layout">
	<aside class="sidebar">
		<h2>Inventory</h2>
		<a href="${pageContext.request.contextPath}/items/dashboard">Dashboard</a>
		<a href="${pageContext.request.contextPath}/items/list">Manage Items</a>
		<a href="${pageContext.request.contextPath}/items/new">Add Item</a>
		<form action="${pageContext.request.contextPath}/logout" method="post">
			<button type="submit" class="logout-btn">Logout</button>
		</form>
	</aside>
	<main class="main-content">
		<header class="topbar">
			<h2>Manage Items</h2>
			<span>Welcome, <c:out value="${sessionScope.fullname}" /></span>
		</header>

		<div class="content-card">
			<div class="table-header">
				<h2>All Items</h2>
				<a class="btn-link" href="${pageContext.request.contextPath}/items/new">+ Add Item</a>
			</div>

			<input type="text" id="searchInput" placeholder="Search items...">

			<div class="table-wrapper">
				<table id="itemTable">
					<thead>
						<tr>
							<th>ID</th>
							<th>Item Name</th>
							<th>Stock</th>
							<th>Price (&#8377;)</th>
							<th>Availability</th>
							<th>Actions</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="i" items="${items}">
							<tr>
								<td>${i.id}</td>
								<td><c:out value="${i.itemName}" /></td>
								<td>${i.quantity}</td>
								<td>${i.price}</td>
								<td><span class="badge ${i.quantity == 0 ? 'out' : (i.quantity < 10 ? 'low' : 'ok')}">${i.availability}</span>
								</td>
								<td class="actions">
									<a class="edit-link" href="${pageContext.request.contextPath}/items/edit?id=${i.id}">Edit</a>
									<form action="${pageContext.request.contextPath}/items/delete" method="post"
										onsubmit="return confirm('Are you sure you want to delete this item?');">
										<input type="hidden" name="id" value="${i.id}">
										<button type="submit" class="delete-btn">Delete</button>
									</form>
								</td>
							</tr>
						</c:forEach>
						<c:if test="${empty items}">
							<tr><td colspan="6">No items found.</td></tr>
						</c:if>
					</tbody>
				</table>
			</div>
		</div>
	</main>
</div>

<script>
	document.getElementById("searchInput").addEventListener("keyup", function() {
		let value = this.value.toLowerCase();
		document.querySelectorAll("#itemTable tbody tr").forEach(function(row) {
			row.style.display = row.innerText.toLowerCase().includes(value) ? "" : "none";
		});
	});
</script>
</body>
</html>