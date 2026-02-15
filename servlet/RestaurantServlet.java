package com.tap.servlet;  
import java.io.IOException;  
import java.util.ArrayList;  
import javax.servlet.ServletException;  
import javax.servlet.annotation.WebServlet;  
import javax.servlet.http.HttpServlet;  
import javax.servlet.http.HttpServletRequest;  
import javax.servlet.http.HttpServletResponse;  
import javax.servlet.http.HttpSession;  
import com.tap.dao.RestaurantDAO;  
import com.tap.daoimpl.RestaurantDAOImpl;  
import com.tap.model.Restaurant;  
@WebServlet("/restaurantServlet")  
public class RestaurantServlet extends HttpServlet {  
	@Override  
	protected void service(HttpServletRequest req, HttpServletResponse resp)  
			throws ServletException, IOException {  
		HttpSession session = req.getSession();  
		RestaurantDAO dao = new RestaurantDAOImpl();  
		ArrayList<Restaurant> list = dao.fetchAllRestaurant();  
		session.setAttribute("restaurantlist", list);  
		resp.sendRedirect("home.jsp");  
	}  
}