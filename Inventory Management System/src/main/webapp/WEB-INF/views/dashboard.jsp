<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="base" value="${totalItems == 0 ? 1 : totalItems}" />
<c:set var="okP" value="${available * 100 / base}" />
<c:set var="lowP" value="${lowStock * 100 / base}" />
<c:set var="outP" value="${outOfStock * 100 / base}" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Admin Dashboard</title>
<style>
* { margin: 0; padding: 0; box-sizing: border-box; font-family: 'Segoe UI', Arial, sans-serif; }
body { background: #eef2f7; color: #1e293b; }
a { text-decoration: none; color: inherit; }
.nav { background: #0f172a; color: #fff; display: flex; align-items: center; gap: 8px; padding: 14px 32px; flex-wrap: wrap; }
.brand { font-size: 21px; font-weight: 700; margin-right: 28px; }
.nav a { padding: 9px 16px; border-radius: 9px; color: #cbd5e1; }
.nav a:hover, .nav a.active { background: #14b8a6; color: #fff; }
.nav form { margin-left: auto; }
.nav button { padding: 9px 20px; background: #ef4444; color: #fff; border: none; border-radius: 9px; cursor: pointer; }
.wrap { max-width: 1280px; margin: auto; padding: 28px; }
.hero { background: linear-gradient(120deg, #0d9488, #2563eb); color: #fff; border-radius: 20px; padding: 34px; display: flex; justify-content: space-between; align-items: center; gap: 20px; flex-wrap: wrap; }
.hero h1 { font-size: 28px; margin-bottom: 6px; }
.hero p { opacity: .9; }
.hero a { background: #fff; color: #0f766e; padding: 12px 24px; border-radius: 12px; font-weight: 600; }
.cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 20px; margin: 24px 0; }
.card, .panel { background: #fff; border-radius: 18px; padding: 22px; box-shadow: 0 6px 20px rgba(15,23,42,.06); }
.card { border-top: 5px solid var(--c); transition: transform .25s; }
.card:hover { transform: translateY(-4px); }
.icon { font-size: 30px; }
.card p { color: #64748b; margin-top: 10px; }
.card h2 { font-size: 38px; color: var(--c); }
.row { display: grid; grid-template-columns: 2fr 1fr; gap: 20px; }
.panel h3 { margin-bottom: 20px; }
.line { margin-bottom: 20px; }
.line div:first-child { display: flex; justify-content: space-between; font-size: 14px; margin-bottom: 7px; }
.track { height: 12px; background: #f1f5f9; border-radius: 20px; overflow: hidden; }
.fill { height: 100%; border-radius: 20px; }
.act { display: block; padding: 15px; border-radius: 12px; background: #f1f5f9; margin-bottom: 12px; font-weight: 600; transition: .25s; }
.act:hover { background: #14b8a6; color: #fff; }
@media (max-width: 850px) { .row { grid-template-columns: 1fr; } }
</style>
</head>
<body>
<nav class="nav">
	<span class="brand">📦 StockMate</span>
	<a class="active" href="${ctx}/items/dashboard">Dashboard</a>
	<a href="${ctx}/items/list">Manage Items</a>
	<a href="${ctx}/items/new">Add Item</a>
	<form action="${ctx}/logout" method="post"><button type="submit">Logout</button></form>
</nav>

<div class="wrap">
	<div class="hero">
		<div>
			<h1>Welcome back, <c:out value="${sessionScope.fullname}" /> 👋</h1>
			<p>Here is what's happening with your inventory.</p>
		</div>
		<a href="${ctx}/items/new">+ Add New Item</a>
	</div>

	<div class="cards">
		<div class="card" style="--c:#2563eb">
		<span class="icon">📦</span>
		<p>Total Items</p>
		<h2>${totalItems}</h2>
		</div>
		<div class="card" style="--c:#16a34a">
		<span class="icon">✅</span>
		<p>Available</p>
		<h2>${available}</h2></div>
		<div class="card" style="--c:#d97706">
		<span class="icon">⚠️</span>
		<p>Low Stock</p>
		<h2>${lowStock}</h2>
		</div>
		<div class="card" style="--c:#dc2626">
		<span class="icon">⛔</span>
		<p>Out of Stock</p>
		<h2>${outOfStock}</h2></div>
	</div>

	<div class="row">
		<div class="panel">
			<h3>Stock Health</h3>
			<div class="line"><div>
			<span>Available</span>
			<b>${available} of ${totalItems}</b>
			</div>
				<div class="track">
				<div class="fill" style="width:${okP}%;background:#16a34a">
				</div></div></div>
			<div class="line"><div><span>Low Stock</span><b>${lowStock} of ${totalItems}</b></div>
				<div class="track"><div class="fill" style="width:${lowP}%;background:#d97706"></div></div></div>
			<div class="line"><div>
			<span>Out of Stock</span>
			<b>${outOfStock} of ${totalItems}</b>
			</div>
				<div class="track">
				<div class="fill" style="width:${outP}%;background:#dc2626">
				</div></div>
				</div>
		</div>
		<div class="panel">
			<h3>Quick Actions</h3>
			<a class="act" href="${ctx}/items/new">➕ Add Item</a>
			<a class="act" href="${ctx}/items/list">📋 Manage Items</a>
		</div>
	</div>
</div>
</body>
</html>