package com.tap.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.tap.model.Cart;
import com.tap.model.CartItem;


@WebServlet("/addToCart")
public class AddToCart extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();


		String image = req.getParameter("image");
		session.setAttribute("image", image);

		String action = req.getParameter("action");

		int itemId = Integer.parseInt(req.getParameter("menuId"));

		Cart cart = (Cart)session.getAttribute("cart");

		if(cart==null) {
			cart = new Cart();
			session.setAttribute("cart", cart);
		}

		if(action==null) {
			int menuId = Integer.parseInt(req.getParameter("menuId"));
			int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
			String menuName = req.getParameter("menuName");
			float price = Float.parseFloat(req.getParameter("price"));

			CartItem item = new CartItem(menuId, restaurantId, menuName, price, 1, price,image);
			cart.addItems(item);
		}else if(action.equals("remove")) {
			cart.remove(itemId);
		}else if(action.equals("inc")) {
			cart.incQuantity(itemId);
		}else if(action.equals("dec")) {
			cart.decQuantity(itemId);
		}
		resp.sendRedirect("cart.jsp");
	}
}