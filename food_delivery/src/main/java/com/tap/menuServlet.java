package com.tap;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImp.Menu_DAOImp;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/menu")
public class menuServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
		
		int restaurantId=Integer.parseInt(request.getParameter("restaurantId"));
		Menu_DAOImp menudaoimp=new Menu_DAOImp();
		List<Menu> allmenu=menudaoimp.getMenuByRestaurantId(restaurantId);
		for(Menu menu:allmenu) {
			System.out.println(menu);
		}
		request.setAttribute("allmenu", allmenu);
		request.setAttribute("restaurantId", restaurantId);
		RequestDispatcher rd=request.getRequestDispatcher("menu.jsp");
		rd.forward(request, response);

}
}
