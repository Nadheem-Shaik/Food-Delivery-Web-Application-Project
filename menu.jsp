<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Menu,java.util.ArrayList"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="menu.css">
<style>
.back {
	width: 100%;
	padding: 12px;
	background: #f44336;
	border: none;
	border-radius: 5px;
	color: white;
	font-size: 16px;
	cursor: pointer;
	width:80px;
}
</style>
</head>
<body>
	<%
	ArrayList<Menu> menulist = (ArrayList<Menu>) session.getAttribute("menulist");
	%>
	<section class="menu-container">
		<a href="home.jsp"><button class="back">Back</button></a>

		<center><h2 class="title">Menu</h2></center>
		<%
		if (menulist != null) {
		%>
		<div class="menu-grid">
			<%
			for (Menu m : menulist) {
			%>
			<div class="menu-card">
				<img src="<%=m.getImagepath() %>" alt="Biryani">
				<div class="card-body">
					<h3><%=m.getMenuName() %></h3>
					<p><%=m.getDescription() %></p>
					<div class="info">
						<span>⭐⭐⭐⭐ 4.5</span> <span>₹<%=m.getPrice() %></span>
					</div>
					<a
						href="addToCart?menuId=<%=m.getMenuID() %>&restaurantId=<%=m.getRestaurantId() %>&menuName=<%=m.getMenuName() %>&price=<%=m.getPrice() %>&image=<%=m.getImagepath() %>"
						class="btn-order">Add to Cart</a>
				</div>
			</div>
			<%
			}
			}else {%>
			<h1>No Menu</h1>
			<%} %>
		</div>
	</section>
</body>
</html>