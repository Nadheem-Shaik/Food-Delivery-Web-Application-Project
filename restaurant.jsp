<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.tap.model.User,com.tap.model.Restaurant,java.util.ArrayList"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="restaurant.css">
</head>
<body>
<section class="restaurant-container">
		<h2 class="title"> Near Popular Restaurants</h2>
        <%ArrayList<Restaurant> restaurantlist = (ArrayList<Restaurant>)session.getAttribute("restaurantlist"); %>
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
</body>
</html>