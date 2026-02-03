package com.tap.servlets;

import java.io.IOException;

import com.tap.daoimpl.MenuDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/cart")
public class CartServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		   HttpSession session=req.getSession();
		  Cart cart=(Cart)session.getAttribute("cart");
		  Integer oldRestaurantId=(Integer)session.getAttribute("oldRestaurantId");
		 int restaurantId=Integer.parseInt(req.getParameter("restaurantId"));
		 if(cart==null||restaurantId!=oldRestaurantId) {
			      cart=new Cart();
			      session.setAttribute("oldRestaurantId",restaurantId );
			      session.setAttribute("cart", cart);
		 }
		 String action=req.getParameter("action");
		 if(action.equals("add")) {
			         addItemsToCart(req,cart);
		 }
		 else if(action.equals("update")) {
			         updateItemsOfCart(req,cart);
		 }
		 else if(action.equals("remove")) {
			           deleteItemsFromCart(req,cart);
			           
		 }
		resp.sendRedirect("cart.jsp");
	}

	private void deleteItemsFromCart(HttpServletRequest req, Cart cart) {
		
		int itemId=Integer.parseInt(req.getParameter("itemId"));
		cart.removeItem(itemId);
	}

	private void updateItemsOfCart(HttpServletRequest req, Cart cart) {
	    int itemId=Integer.parseInt(req.getParameter("itemId"));
	    int quantity=Integer.parseInt(req.getParameter("quantity"));
	    cart.updateItem(itemId, quantity);
		
	}

	private void addItemsToCart(HttpServletRequest req, Cart cart) {
		
		int itemId=Integer.parseInt(req.getParameter("itemId"));
		int quantity=Integer.parseInt(req.getParameter("quantity"));
		MenuDAOImpl menudaoimpl=new MenuDAOImpl();
	    Menu menu=menudaoimpl.getMenu(itemId);
	    String itemName=menu.getName();
	    Double itemPrice=menu.getPrice();
	    CartItem cartItem=new CartItem(itemId,itemName,quantity,itemPrice);
	    cart.addItem(cartItem);
		
		
	}

	
	
}



