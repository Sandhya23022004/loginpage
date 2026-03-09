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
@WebServlet("/registrationServlet")
	public class registrationservlet extends HttpServlet{
		@Override
		protected void service(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
		{String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		PrintWriter out=response.getWriter();	
		
		
		userdaoimp udi=new userdaoimp();
		user user=new user(name,email,password);
		int res=udi.insert(user);
		if(res==1)
		{
	
			response.sendRedirect("login.html");

		}
		
		else
		{
			response.sendRedirect("notregistered.html");
		}
		
		
		
		
		}

	}


