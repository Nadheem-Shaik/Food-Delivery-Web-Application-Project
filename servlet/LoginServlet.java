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
import com.tap.dao.UserDAO;  
import com.tap.daoimpl.RestaurantDAOImpl;  
import com.tap.daoimpl.UserDAOImpl;  
import com.tap.model.Restaurant;  
import com.tap.model.User;  
@WebServlet("/loginServlet")  
public class LoginServlet extends HttpServlet {  
	@Override  
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, 
	IOException {  
		HttpSession session = req.getSession();  
		String email = req.getParameter("email");  
		String password= req.getParameter("password");  
		UserDAO userDAO = new UserDAOImpl();  
		User user = userDAO.fetchUserByEmail(email);  
		if(user!=null && password.equals(user.getPassword())) {  
			session.setAttribute("user", user);  
			resp.sendRedirect("restaurantServlet");  
		}else {  
			resp.sendRedirect("failure.jsp");  
		}  
	} 
}