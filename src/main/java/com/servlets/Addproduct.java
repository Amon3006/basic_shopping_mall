package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Addproduct
 */
@WebServlet("/AddProduct")
public class Addproduct extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Connection connection;
	private PreparedStatement pstGetCategory;
	private PreparedStatement pstPostProduct;
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Addproduct() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineshopping", "root", "cdac");
			pstGetCategory = connection.prepareStatement("select categoryId from products ");
			 pstPostProduct = connection.prepareStatement("insert into products values ?,?,?,?,?");
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().println("hi");
		System.out.println("in post method");
		String cid=request.getParameter("categoryId");
		String desc=request.getParameter("productdescription");
		String pid=request.getParameter("productid");
		String image=request.getParameter("productimageurl");
		String price=request.getParameter("productprice");
		
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		PrintWriter out=response.getWriter();
		try {
			out.println("<html>");
			out.println("<body>");
			out.println("<form action='AddProduct' method='post'>");
			out.println("<select name='categoryId'>");
			
			ResultSet set= pstGetCategory.executeQuery();
			while(set.next()) {
				
				System.out.println(set.getInt(1));
				out.println("<option>"+set.getInt(1)+"</option>");
			}
			out.println("</select>");
			out.println("<br><input type='text' name ='productdescription' placeholder='description'>");
			out.println("<br><input type='text' name ='productid' placeholder='id'>");
			out.println("<br><input type='text' name ='productimageurl' placeholder='url' >");
			out.println("<br><input type='text' name ='productprice'placeholder='price'>");
			out.println("<br><input type='submit'>");
			
			
			
			out.println("</form>");
			
			out.println("</body>");
			out.println("</html>");
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
	}
	
	

}
