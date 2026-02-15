package com.tap.servlet;  
import java.io.IOException;  
import javax.servlet.ServletException;  
import javax.servlet.annotation.WebServlet;  
import javax.servlet.http.HttpServlet;  
import javax.servlet.http.HttpServletRequest;  
import javax.servlet.http.HttpServletResponse;  
import com.tap.dao.UserDAO;  
import com.tap.daoimpl.UserDAOImpl;  
import com.tap.model.User;  
@WebServlet("/registerServlet")  
public class RegisterServlet extends HttpServlet {  
	@Override  
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, 
	IOException {  
		String name = req.getParameter("name");  
		String email = req.getParameter("email");  
		String phoneNumber = req.getParameter("phoneNumber");  
		String password = req.getParameter("password");  
		String address = req.getParameter("address");  
		User user = new User(name, email, phoneNumber, password, address);  
		UserDAO userDAO = new UserDAOImpl();  
		int status = userDAO.addUser(user);  
		if(status==1) {  
			resp.sendRedirect("login.jsp");  
		}else {  
			resp.sendRedirect("failure.jsp");  
		}  
	}  
}