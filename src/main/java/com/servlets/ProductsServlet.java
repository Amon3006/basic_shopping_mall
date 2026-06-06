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
 * Servlet implementation class ProductsServlet
 */
@WebServlet("/Product")
public class ProductsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		System.out.print("hi");
		
		try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineshopping", "root",
				"cdac");
				PreparedStatement pstProducts = connection
						.prepareStatement("select * from products where categoryId=?")) {
			pstProducts.setString(1, request.getParameter("categoryId"));
			ResultSet result = pstProducts.executeQuery();
			PrintWriter out=response.getWriter();
			
			out.println("<html>");
			out.println("<body>");
			out.println("<table border='1'>");
			out.println("<thead>");
			out.println("<td>product</td>");
			out.println("<td>productDescription</td>");
			out.println("<td>productImage</td>");
			out.println("<td>productPrtice</td>");
			out.println("</thead>");
			while(result.next()) {	
				out.println("<tr>");
				out.println("<td>"+result.getInt("productId")+"</td>");
				out.println("<td>"+result.getString("productdescription")+"</td>");
				out.println("<td><img src ="+result.getString("productImageUrl")+" height='100' width='100'></td>");
				out.println("<td>"+result.getString("productprice")+"</td>");
				out.println("</tr>");
				}
			
			out.println("</table>");
			out.println("</body>");
			out.println("</html>");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
