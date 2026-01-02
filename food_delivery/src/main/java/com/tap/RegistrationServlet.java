package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.DAOImp.UserDAOImp;
import com.tap.DAOImp.User_DAOImp;

import com.tap.model.userold;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/registrationServlet")
public class RegistrationServlet  extends HttpServlet{
	@Override
	protected void service(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		int phonenumber=Integer.parseInt(request.getParameter("phonenumber"));
		String address=request.getParameter("address");
		PrintWriter out=response.getWriter();
		
		User user=new User(name,email,password,phonenumber,address);
		UserDAOImp userdaoimp=new UserDAOImp();
		int result=userdaoimp.addUser(user);
		if(result==1) {
			response.sendRedirect("login.html");
		}
		else {
			out.print(name+" , You have  not successfully registered!!");
		}
	}

}
