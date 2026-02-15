<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart,com.tap.model.CartItem"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>
<link rel="stylesheet" href="checkout.css">
</head>

<body>

	<section class="checkout-container">
		<h2 class="title">Checkout</h2>

		<form action="checkoutServlet" method="post">
			<div class="checkout-grid">

				<!-- Billing Details -->
				<div class="checkout-form">
					<h3>Billing Details</h3>

					<label>Full Name</label> <input type="text" name="name" required>

					<label>Email</label> <input type="email" name="email" required>

					<label>Phone</label> <input type="tel" name="phone" required>

					<label>Delivery Address</label>
					<textarea name="address" rows="3" required></textarea>

					<h3>Payment Method</h3>
					<label><input type="radio" name="payment" value="COD"
						required> COD</label> <label><input type="radio"
						name="payment" value="CARD"> Card</label> <label><input
						type="radio" name="payment" value="UPI"> UPI</label>
				</div>

				<!-- Order Summary -->
				<div class="order-summary">
					<h3>Order Summary</h3>

					<%
					Cart cart = (Cart) session.getAttribute("cart");
					double total = 0;
					double deliveryFee = 40;

					if (cart != null && !cart.getAllItems().isEmpty()) {
						for (CartItem item : cart.getAllItems().values()) {
							double itemTotal = item.getQuantity() * item.getPrice();
							total += itemTotal;
					%>

					<div class="summary-item">
						<span><%=item.getName()%> x <%=item.getQuantity()%></span> <span>₹<%=itemTotal%></span>
					</div>

					<%
					}
					}
					%>

					<div class="summary-total">
						<strong>Delivery Fee</strong> <strong>₹<%=deliveryFee %></strong>
					</div>
					<div class="summary-total">
						<strong>Total Amount</strong> <strong>₹<%=total + deliveryFee%></strong>
					</div>

					<button type="submit" class="btn-order">Place Order</button>
				</div>

			</div>
		</form>
	</section>

</body>
</html>