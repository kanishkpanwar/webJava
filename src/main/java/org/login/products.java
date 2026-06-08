package org.login;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Servlet implementation class products
 */
@WebServlet("/products")
public class products extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	      try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost/webjava","root","cdac")) {
				PreparedStatement psProducts=connection.prepareStatement("select *from products where categoryid=?");
				
				
				// what this code did it do 
				
				
				String tmp=request.getParameter("categoryid");
				int categoryid=Integer.parseInt(tmp);
				psProducts.setInt(1, categoryid);

			try {
				ResultSet result=psProducts.executeQuery();
				
				PrintWriter out=response.getWriter();
				out.println("<html>");
				out.println("<body>");
				out.println("<table border='1'>");
				out.println("<tr>");
				out.println("<th> Name</th>");
				out.println("<th> decription</th>");
				
				out.println("<th> price</th>");
				out.println("<th> price</th>");
				out.println("</tr>");
				while(result.next()) {	
					out.println("<tr>");
					out.println("<td>"+result.getInt("productid")+"</td>");
					out.println("<td>"+result.getString("productdescription")+"</td>");
					out.println("<td><img src ="+result.getString("productImageUrl")+" height='100' width='100'></td>");
					out.println("<td>"+result.getString("productprice")+"</td>");
					out.println("</tr>");
					}
				out.println("</table>");
//				<button type="button" onclick="window.location.href='https://example.com';">
//				  Go to Example
//				</button>
				out.println("<a href='addproducts.html' style='font-weight: bold; color: #007bff;'>➕ Add New Product to this Store</a>");
				out.println("</body>");
				out.println("<html>");
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			
			
		  } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		  }
		
	}

}
