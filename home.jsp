<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.User,com.tap.model.Restaurant,java.util.ArrayList"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="home.css">
</head>
<body>
	<%
	User user = (User) session.getAttribute("user");
	%>
    <%ArrayList<Restaurant> restaurantlist = (ArrayList<Restaurant>)session.getAttribute("restaurantlist"); %>
	<%
	if (user != null) {
	%>
	<header class="header">
		<nav class="navbar">

			<!-- Logo -->
			<div class="logo">
			<h3><a href="home.jsp" 
			style="text-decoration: none; 
              color: white; 
              background: linear-gradient(45deg, #ff416c, #ff4b2b); 
              padding: 8px 18px; 
              border-radius: 8px; 
              font-weight: bold; 
              box-shadow: 0 4px 10px rgba(0,0,0,0.3);"
			>Nadheem Food App</a></h3>
			</div>	

			<!-- Navigation Links -->
			<ul class="nav-links">
				<li><a href="restaurantServlet" class="active">Home</a></li>
				<li><a href="restaurant.jsp">Restaurants</a></li>
				<li><a href="cart.jsp">Cart 🛒</a></li>
			</ul>
			<!-- Auth Buttons -->
			<div class="auth">
			<span class="not-logged">Welcome, <b style="color:#f44336;"><%=user.getUserName() %></b></span>
				<a href="login.jsp" class="btn login">Login</a> <a
					href="register.jsp" class="btn signup">Sign Up</a> <a href="logoutServlet"
					class="btn login">Logout</a>
			</div>

		</nav>
	</header>
	<section class="restaurant-container">
		<h2 class="title">Popular Restaurants</h2>
        <%if(restaurantlist!=null){ %>
		<div class="restaurant-grid">
        <%for(Restaurant restaurant : restaurantlist){%>
			<div class="restaurant-card">
				<img src="<%=restaurant.getImagePath() %>"
					alt="Restaurant">
				<div class="card-body">
					<h3><%=restaurant.getRestaurantName() %></h3>
					<p><%=restaurant.getCuisineType() %></p>
					<div class="info">
						<span>⭐⭐⭐⭐ <%=restaurant.getRating() %></span> <span><%=restaurant.getDeliveryTime() %> mins</span>
					</div>
					<a href="menuServlet?restaurantId=<%=restaurant.getRestaurantId() %>" class="btn-order">View Menu</a>
				</div>
			</div>
		<%}} %>
		</div>
	</section>
	<%
	} if(user==null) {
	%>
	<header class="header">
		<nav class="navbar">

			<!-- Logo -->
			<div class="logo">
				<marquee scrollamount="3.5"><img src="images/logo.webp" alt="" width="60px"></marquee>
			</div>

			<!-- Navigation Links -->
			<ul class="nav-links">
				<li><a href="restaurantServlet" class="active">Home</a></li>
				<li><a href="restaurant.jsp">Restaurants</a></li>
				<li><a href="cart.jsp">Cart 🛒</a></li>
			</ul>

			<!-- Auth Buttons -->
			<div class="auth">
				<span class="not-logged">You haven't logged in</span> <a
					href="login.jsp" class="btn login">Login</a> <a href="register.jsp"
					class="btn signup">Sign Up</a>
			</div>

		</nav>
	</header>
	<section class="restaurant-container">
	<center><h3><a href="home.jsp" 
	style="text-decoration: none; 
              color: white; 
              background: linear-gradient(45deg, #ff416c, #ff4b2b); 
              padding: 8px 18px; 
              border-radius: 8px; 
              font-weight: bold; 
              box-shadow: 0 4px 10px rgba(0,0,0,0.3);"
	>Welcome To Nadheem Food App</a></h3></center>
		<h2 class="title">Popular Restaurants</h3>
        <%if(restaurantlist!=null){ %>
		<div class="restaurant-grid">
        <%for(Restaurant restaurant : restaurantlist){%>
			<div class="restaurant-card">
				<img src="<%=restaurant.getImagePath() %>"
					alt="Restaurant">
				<div class="card-body">
					<h3><%=restaurant.getRestaurantName() %></h3>
					<p><%=restaurant.getCuisineType() %></p>
					<div class="info">
						<span>⭐⭐⭐⭐ <%=restaurant.getRating() %></span> <span><%=restaurant.getDeliveryTime() %> mins</span>
					</div>
					<a href="menuServlet?restaurantId=<%=restaurant.getRestaurantId() %>" class="btn-order">View Menu</a>
				</div>
			</div>
		<%}} %>
		</div>
	</section>
	<%
	}
	%>
</body>
</html>