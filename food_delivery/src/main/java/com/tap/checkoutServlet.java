package com.tap;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.DAOImp.OrderItem_DAOImp;
import com.tap.DAOImp.Order_DAOImp;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;

import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/checkout")
public class checkoutServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session=req.getSession();
        Cart cart=(Cart)session.getAttribute("cart");
        User user=(User)session.getAttribute("user");
        int restaurantId=(Integer)session.getAttribute("oldRestaurantId");
        String address=req.getParameter("address");
        String paymentMode=req.getParameter("paymentMethod");
        if(user==null) {
        	System.out.println("User in session = " + user);

        	RequestDispatcher rd=req.getRequestDispatcher("login.html");
        	rd.forward(req, resp);
        
        }
        if(cart!=null&&user!=null&&!cart.getItems().isEmpty()) {
        	Order order=new Order();
        	order.setUserId(user.getUserId());
        	order.setRestaurantId(restaurantId);
        	order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        	order.setAddress(address);
        	order.setStatus("Pending");
        	order.setPaymentMode(paymentMode);
        	
        	double totalAmount=0.0;
        	for(CartItem item:cart.getItems().values()) {
        		totalAmount=totalAmount+item.getQuantity()*item.getPrice();
        	}
        	order.setTotalAmount(totalAmount);
        	Order_DAOImp orderdaoimp=new Order_DAOImp();
        	int orderId=orderdaoimp.insertOrder(order);
        	for(CartItem item:cart.getItems().values()) {
        		int itemId=item.getItemId();
        		int quantity=item.getQuantity();
        		double totalPrice=item.getPrice();
        		
        		OrderItem orderItem=new OrderItem();
        		orderItem.setOrderId(orderId);
        		orderItem.setMenuId(itemId);
        		orderItem.setQuantity(quantity);
        		orderItem.setTotalAmount(totalPrice);
        		
        		OrderItem_DAOImp orderitemdaoimp=new OrderItem_DAOImp();
        		orderitemdaoimp.insertOrderItem(orderItem);
        	}
        	session.removeAttribute("cart");
        	session.removeAttribute("oldRestaurantId");
        	resp.sendRedirect("orderConformation.jsp");
        }else {
        		resp.sendRedirect("cart.jsp");
        	}
        	
        }
        
	}


