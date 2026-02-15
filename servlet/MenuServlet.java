package com.tap.servlet;  
import java.io.IOException;  
import java.util.ArrayList;  
import javax.servlet.ServletException;  
import javax.servlet.annotation.WebServlet;  
import javax.servlet.http.HttpServlet;  
import javax.servlet.http.HttpServletRequest;  
import javax.servlet.http.HttpServletResponse;  
import javax.servlet.http.HttpSession;  
import com.tap.dao.MenuDAO;  
import com.tap.daoimpl.MenuDAOImpl;  
import com.tap.model.Menu;  
@WebServlet("/menuServlet")  
public class MenuServlet extends HttpServlet {  
	@Override  
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, 
	IOException {  
		HttpSession session = req.getSession();  
		String restIdStr = req.getParameter("restaurantId");  
		if (restIdStr == null) {  
			resp.sendRedirect("restaurants.jsp");  
			return;  
		}  
		int restaurantId = Integer.parseInt(restIdStr);  
		//      
//		Store restaurantId in session (IMPORTANT)  
		session.setAttribute("restaurantId", restaurantId);  
		MenuDAO menuDAO = new MenuDAOImpl();  
		ArrayList<Menu> menulist = menuDAO.getMenuByRestaurantId(restaurantId);  
		session.setAttribute("menulist", menulist);  
		resp.sendRedirect("menu.jsp");  
	}  
}