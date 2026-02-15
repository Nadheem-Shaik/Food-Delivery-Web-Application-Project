package com.tap.servlet;  
import java.io.IOException;
import java.time.LocalDateTime;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.tap.dao.OrderDAO;
import com.tap.dao.OrderItemDAO;
import com.tap.daoimpl.OrderDAOImpl;
import com.tap.daoimpl.OrderItemDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;  
@WebServlet("/checkoutServlet")  
public class CheckoutServlet extends HttpServlet {  
	@Override  
	protected void service(HttpServletRequest req, HttpServletResponse resp)  
			throws ServletException, IOException {  
		HttpSession session = req.getSession();  
		User user = (User) session.getAttribute("user");  
		Cart cart = (Cart) session.getAttribute("cart");  
		Integer restaurantId = (Integer) session.getAttribute("restaurantId");  
		// Basic validation  
		if(user == null || cart == null || cart.getAllItems().isEmpty() || restaurantId == null){  
			resp.sendRedirect("cart.jsp");  
			return;  
		}  
		// Get form data  
		String name = req.getParameter("name");  
		String email = req.getParameter("email");  
		String phone = req.getParameter("phone");  
		String address = req.getParameter("address");  
		String payment = req.getParameter("payment");  
		// Calculate total  
		double total = 0;  
		for(CartItem item : cart.getAllItems().values()) {  
			total += item.getQuantity() * item.getPrice();  
		}  
		try {  
			// Create order object  
			Order order = new Order();  
			order.setUserId(user.getUserId());  
			order.setRestaurantId(restaurantId);  
			order.setName(name);  
			order.setEmail(email);  
			order.setPhone(phone);  
			order.setAddress(address);  
			order.setPaymentMethod(payment);  
			order.setTotalAmount(total);  
			order.setStatus("PLACED");  
			order.setOrderDate(LocalDateTime.now());  
			// Insert order into DB  
			OrderDAO orderDAO = new OrderDAOImpl();  
			int orderId = orderDAO.addOrder(order); // returns generated orderId  
			if(orderId > 0) {  
				// Insert order items  
				OrderItemDAO orderItemDAO = new OrderItemDAOImpl();  
				boolean allItemsInserted = true;  
				for(CartItem item : cart.getAllItems().values()) {  
					double itemTotal = item.getQuantity() * item.getPrice();  
					OrderItem orderItem = new OrderItem(orderId, item.getItemId(), item.getPrice(), item.getQuantity(), 
							itemTotal);  
					int status = orderItemDAO.insertOrderItem(orderItem);  
					if(status != 1) {  
						allItemsInserted = false;  
						break;  
					}  
				}  
				if(allItemsInserted) {  
					// Clear cart  
					session.removeAttribute("cart");  
					// Store orderId in session  
					session.setAttribute("orderId", orderId);  
					resp.sendRedirect("placeorder.jsp");  
				} else {  
					resp.sendRedirect("failure.jsp");  
				}  
			} else {  
				resp.sendRedirect("failure.jsp");  
			}  
		} catch(Exception e) {  
			e.printStackTrace();  
			resp.sendRedirect("failure.jsp");  
		}  
	}  
}  
//  
//  
// private PrintWriter pw;  
//  
// @Override  
// protected void service(HttpServletRequest req, HttpServletResponse resp)  
// throws ServletException, IOException {  
//  
// resp.setContentType("text/html");  
// pw = resp.getWriter();  
//  
// HttpSession session = req.getSession();  
//  
// User user = (User) session.getAttribute("user");  
// Cart cart = (Cart) session.getAttribute("cart");  
// Integer restaurantId = (Integer) session.getAttribute("restaurantId");  
//  
// pw.println("<h2>CHECKOUT DEBUG OUTPUT</h2>");  
// pw.println("<hr>");  
//  
// /* ===== SESSION DATA ===== */  
// pw.println("<h3>Session Data</h3>");  
// pw.println("User : " + user + "<br>");  
// pw.println("Cart : " + cart + "<br>");  
// pw.println("RestaurantId : " + restaurantId + "<br>");  
//  
// if (cart != null) {  
// pw.println("Cart Items Count : " + cart.getAllItems().size() + "<br>");  
// }  
//  
// pw.println("<hr>");  
//  
// /* ===== FORM DATA ===== */  
// pw.println("<h3>Form Data</h3>");  
// pw.println("Name : " + req.getParameter("name") + "<br>");  
// pw.println("Email : " + req.getParameter("email") + "<br>");  
// pw.println("Phone : " + req.getParameter("phone") + "<br>");  
// pw.println("Address : " + req.getParameter("address") + "<br>");  
// pw.println("Payment : " + req.getParameter("payment") + "<br>");  
//  
// pw.println("<hr>");  
//  
// /* ===== VALIDATION ===== */  
// if (user == null) {  
// pw.println("<h3 style='color:red'>ERROR: User is NULL</h3>");  
// return;  
// }  
//  
// if (cart == null) {  
// pw.println("<h3 style='color:red'>ERROR: Cart is NULL</h3>");  
// return;  
// }  
//  
// if (cart.getAllItems().isEmpty()) {  
// pw.println("<h3 style='color:red'>ERROR: Cart is EMPTY</h3>");  
// return;  
// }  
//  
// if (restaurantId == null) {  
// pw.println("<h3 style='color:red'>ERROR: RestaurantId is NULL</h3>");  
// return;  
// }  
//  
// /* ===== CART ITEMS ===== */  
// pw.println("<h3>Cart Items</h3>");  
// double total = 0;  
//  
// for (CartItem item : cart.getAllItems().values()) {  
// double itemTotal = item.getQuantity() * item.getPrice();  
// total += itemTotal;  
//  
// pw.println(  
// "MenuId: " + item.getItemId()  
// + " | Name: " + item.getName()  
// + " | Price: " + item.getPrice()  
// + " | Qty: " + item.getQuantity()  
// + " | Total: " + itemTotal  
// + "<br>"  
// );  
// }  
//  
// pw.println("<hr>");  
// pw.println("<h3>Grand Total : ₹" + total + "</h3>");  
// pw.println("<h3 style='color:green'>ALL DATA RECEIVED SUCCESSFULLY</h3>");  
// }  
//}  
//  
//  
//  
//  
