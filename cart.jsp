<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart,com.tap.model.CartItem"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="cart.css">
</head>
<body>
	<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cart | Foodie</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
	<%
	Cart cart = (Cart) session.getAttribute("cart");
	String image = (String) session.getAttribute("image");
	%>
	<%
	if (cart == null || cart.getAllItems().isEmpty()) {
	%>
	<section class="cart-container">
		<h1 class="title">Your Cart</h1>
		<center>
			<img alt="No Image" src="images/empty.jpg" width=400px>
			<h1 style="color: red; text-align: center;">⚠ Please Add Items
				To Cart</h1>
		</center>
		<%
		} else {
		%>
		<center>
			<h2 class="title">Your Cart</h2>
		</center>
		<div class="cart-grid">
			<%
			for (CartItem item : cart.getAllItems().values()) {
			%>
			<div class="cart-item">
				<img src="<%=item.getImagePath()%>" alt="No Image">
				<div class="item-details">
					<h3><%=item.getName()%></h3>
					<p>
						₹<%=item.getPrice()%></p>
					<div class="quantity">
						<a href="addToCart?action=dec&menuId=<%=item.getItemId()%>"><button
								class="qty-btn">-</button></a> <span><%=item.getQuantity()%></span>
						<a href="addToCart?action=inc&menuId=<%=item.getItemId()%>"><button
								class="qty-btn">+</button></a>
					</div>
				</div>
				<div class="item-actions">
					<a href="addToCart?action=remove&menuId=<%=item.getItemId()%>"><button
							class="btn-remove">Remove</button></a>
				</div>
			</div>
			<%
			}
			%>
		</div>
		<center>
			<div class="item-actions" style="margin-top: 15px;">
				<a href="menu.jsp"><button class="btn-remove">Add More
						Items</button></a>
			</div>
			<div class="cart-summary">
				<h3>
					Total Amount : ₹<%=cart.totalAmount()%></h3>
				<a href="checkout.jsp" class="btn-order">Checkout</a>
			</div>
		</center>
	</section>
	<%
	}
	%>
</body>
</html>

</body>
</html>