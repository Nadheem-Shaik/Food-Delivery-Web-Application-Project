<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Order,java.util.ArrayList"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
body {
	margin: 0;
	padding: 0;
	font-family: "Segoe UI", Arial, sans-serif;
	background-color: #f4f6f8;
}

center {
	margin-top: 50px;
}

h2 {
	margin-bottom: 25px;
	color: #333;
	font-size: 28px;
}

table {
	border-collapse: collapse;
	width: 85%;
	background-color: #ffffff;
	border-radius: 8px;
	overflow: hidden;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

th {
	background-color: #ff4d4d;
	color: #ffffff;
	font-weight: 600;
	padding: 12px;
}

td {
	padding: 12px;
	color: #333;
	border-bottom: 1px solid #eee;
}

tr:nth-child(even) td {
	background-color: #fafafa;
}

tr:hover td {
	background-color: #fff0f0;
}

p {
	font-size: 18px;
	color: #666;
}

button {
	margin-top: 25px;
	padding: 10px 25px;
	background-color: #ff4d4d;
	border: none;
	border-radius: 6px;
	color: white;
	font-size: 16px;
	cursor: pointer;
}

button:hover {
	background-color: #e63b3b;
}
</style>
</head>
<body>
	<center>

		<h2>My Orders</h2>
		<%
		ArrayList<Order> orderList = (ArrayList<Order>) session.getAttribute("orderList");
		if (orderList == null || orderList.isEmpty()) {
		%>
		<p>You have not placed any orders yet.</p>
		<%
		} else {
		%>
		<table border="1" cellpadding="10">
			<tr>
				<th>Order ID</th>
				<th>Restaurant ID</th>
				<th>Total Amount</th>
				<th>Status</th>
				<th>Order Date</th>
			</tr>
			<%
			for (Order order : orderList) {
			%>
			<tr>
				<td>#FD<%=order.getOrderId()%></td>
				<td><%=order.getRestaurantId()%></td>
				<td>₹<%=order.getTotalAmount()%></td>
				<td><%=order.getStatus()%></td>
				<td><%=order.getOrderDate()%></td>
			</tr>
			<%
			}
			%>
		</table>
		<%
		}
		%>

		<a href="home.jsp"><button>Back to Home</button></a>
	</center>
</body>
</html>