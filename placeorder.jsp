<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Placed</title>
<link rel="stylesheet" href="placeorder.css">
</head>
<body>
<%
    Integer orderId = (Integer) session.getAttribute("orderId");
    if(orderId != null){
%>
	<section class="order-confirmation">
		<div class="confirmation-card">
			<img src="https://education.uoc.ac.in/images/ezgif.com-crop.gif" alt="Order Placed">
			<h2>Thank You!</h2>
			<p>Your order has been placed successfully.</p>
			<p>
				Order Number: <strong>#FD<%= orderId %></strong>
			</p>
			<p>
				Expected Delivery Time: <strong>30-40 mins</strong>
			</p>
			<a href="home.jsp" class="btn-order">Back to Home</a>
		</div>
	</section>
<%
    } else {
%>
	<p style="text-align:center; color:red;">No order information found.</p>
	<a href="home.jsp" class="btn-order">Back to Home</a>
<%
    }
%>
</body>
</html>