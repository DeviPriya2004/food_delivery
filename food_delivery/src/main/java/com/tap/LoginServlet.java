package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.DAOImp.UserDAOImp;
import com.tap.DAOImp.User_DAOImp;
import com.tap.model.User;
import com.tap.model.userold;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
		
	  User user=new User();
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		PrintWriter out=response.getWriter();
	

		UserDAOImp userdaoimp=new UserDAOImp();
		String originalPassword=userdaoimp.getUser(email);

		if(originalPassword==null) {
			out.print("Please register!!");
			
		}
		else if(originalPassword.equals(password)) {
			HttpSession session=request.getSession(true);
			session.setAttribute("user", user);
			response.sendRedirect("restaurant");
			
		}
		else {
			out.print("Incorrect password.");
		}
	}


}
