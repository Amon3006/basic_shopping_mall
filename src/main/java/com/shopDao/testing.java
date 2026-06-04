package com.shopDao;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/Login")
public class testing extends HttpServlet {
	
	
public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException,ServletException{
	
		
		PrintWriter out= response.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineshopping","root","cdac");
			PreparedStatement pstGetUser = con.prepareStatement("select * from users where username=? and password=? ")) {
		pstGetUser.setString(1,request.getParameter("username"));
		pstGetUser.setString(2,request.getParameter("password"));
		try (ResultSet set = pstGetUser.executeQuery()) {
			
			
			if(set.next()) {
				out.println("user is Authnticated");
				response.sendRedirect("CategoryServlets");
			}
			else {
				out.println("Saale choor");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
}
}