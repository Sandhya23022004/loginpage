package com.tap.servlet;

import java.io.IOException;
import java.io.PrintWriter;


import com.tap.daoimp.userdaoimp;
import com.tap.model.user;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/LoginServlet")
public class LoginServlet  extends HttpServlet{
	@Override
	protected void service(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
	{
	String email=request.getParameter("email");
	String password=request.getParameter("password");
	
	userdaoimp udi=new userdaoimp();
	String originalpassword=udi.getUser(email);
	
	
	PrintWriter out=response.getWriter();
	user user=new user();
	
	if(originalpassword==null)
	{
		response.sendRedirect("pleaseregister.html");
	}
	else if(password.equals(originalpassword))
	{
		 HttpSession session = request.getSession(true);
         session.setAttribute("user", user);
		
         response.sendRedirect("success.html");
}

	else
	{
		  response.sendRedirect("unsuccessfull.html");
	}
	
	}

}
