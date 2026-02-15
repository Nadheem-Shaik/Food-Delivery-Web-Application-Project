package com.tap.servlet;  
import java.io.IOException;  
import java.util.ArrayList;  
import javax.servlet.ServletException;  
import javax.servlet.annotation.WebServlet;  
import javax.servlet.http.HttpServlet;  
import javax.servlet.http.HttpServletRequest;  
import javax.servlet.http.HttpServletResponse;  
import javax.servlet.http.HttpSession;  
import com.tap.dao.OrderDAO;  
import com.tap.daoimpl.OrderDAOImpl;  
import com.tap.model.Order;  
import com.tap.model.User;  
@WebServlet("/myOrdersServlet")  
public class MyOrdersServlet extends HttpServlet {  
	@Override  
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)  
			throws ServletException, IOException {  
		HttpSession session = req.getSession();  
		User user = (User) session.getAttribute("user");  
		if(user != null){  
			OrderDAO orderDAO = new OrderDAOImpl();  
			ArrayList<Order> orders = orderDAO.fetchOrdersByUserId(user.getUserId());  
			session.setAttribute("orderList", orders);  
			resp.sendRedirect("myorders.jsp"); // Forward to JSP  
		} else {  
			resp.sendRedirect("login.jsp"); // If user not logged in  
		}  
	}  
}