package com.tap;

import java.io.IOException;
import java.util.List;

import com.tap.DAO.Restaurant_DAO;
import com.tap.DAOImp.Restaurant_DAOImp;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/restaurant")
public class RestaurantServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
		Restaurant_DAOImp restaurantdaoimp=new Restaurant_DAOImp();
		List<Restaurant> allrestaurant=restaurantdaoimp.getAllRestaurants();
		request.setAttribute("allrestaurant", allrestaurant);

		RequestDispatcher rd=request.getRequestDispatcher("restaurant.jsp");
		rd.forward(request, response);
		
	}

}
