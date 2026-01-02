package com.tap;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.tap.DAOImp.Menu_DAOImp;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;


@WebServlet("/cart")
public class CartServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession();
		Cart cart=(Cart)session.getAttribute("cart");
		Integer oldRestaurantId=(Integer)session.getAttribute("oldRestaurantId");
		int restaurantId=Integer.parseInt(request.getParameter("restaurantId"));
		if(oldRestaurantId == null ||cart==null||oldRestaurantId!=restaurantId) {
			cart=new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("oldRestaurantId", restaurantId);
		}
		String action=request.getParameter("action");
		if("add".equals(action)) {
			addItemToCart(request,cart);
		}
		else if(action.equals("update")){
			updateItemToCart(request,cart);
		}
		else if(action.equals("delete")) {
			deleteItemToCart(request,cart);
		}
		response.sendRedirect("cart.jsp");
	}
	private void addItemToCart(HttpServletRequest request, Cart cart) {
		int itemId=Integer.parseInt(request.getParameter("menuId"));
		int quantity=Integer.parseInt(request.getParameter("quantity"));
		Menu_DAOImp menudaoimp=new Menu_DAOImp();
		Menu menu=menudaoimp.getMenu(itemId);
		String name=menu.getItemName();
		double price=menu.getPrice();
		CartItem cartItem=new CartItem(name,quantity,price,itemId);
		cart.addItem(cartItem);
		
	}
	private void updateItemToCart(HttpServletRequest request, Cart cart) {
		int itemId=Integer.parseInt(request.getParameter("itemId"));
		int quantity=Integer.parseInt(request.getParameter("quantity"));
		cart.updateItem(itemId, quantity);
	
    }
	private void deleteItemToCart(HttpServletRequest request,Cart cart) {
		int itemId=Integer.parseInt(request.getParameter("itemId"));
		cart.removeItem(itemId);
	}

	

	


	}

