package com.servlets;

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

/**
 * Servlet implementation class CategoryServlets
 */
@WebServlet("/CategoryServlets")
public class CategoryServlets extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */

	private Connection connection;
	private PreparedStatement pstGetCategory;

	public CategoryServlets() {
		super();
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineshopping", "root", "cdac");
			pstGetCategory = connection.prepareStatement("select * from category");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(req.getContextPath());
		PrintWriter out = response.getWriter();

		out.println("<html>");
		out.println("<body>");
		out.println("<table >");
		out.println("<table border=1>");
		out.println("<thead>");
		out.println("<tr>");
		out.println("<td>Category</td>");
		out.println("<td>Category Description</td>");
		out.println("<td> Image        </td>");
		out.println("</tr>");
		out.println("</thead>");
		out.println("<tbody>");
		  
		try (ResultSet result = pstGetCategory.executeQuery()) {
			while(result.next()) {
				out.println("<tr>");
				out.println("<td> <a href ='Product?categoryId="+result.getInt("categoryId")+"'>"+result.getString("categoryNAme")+"</td>");
				out.println("<td>"+result.getString("categoryDescription")+"</td>");				
				out.println("<td><img src ="+result.getString("categoryImageUrl")+" heigth='100' width='100'></td>");				
				out.println("</tr>");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		out.println("</tbody>");
		out.println("</table>");
		out.println("</body>");
		out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletreq req, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(req, response);
	}

}
