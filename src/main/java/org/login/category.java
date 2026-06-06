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
 * Servlet implementation class category
 */
@WebServlet("/category")
public class category extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public category() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost/webjava","root","cdac")) {
			PreparedStatement psALLCategory=connection.prepareStatement("select *from category");
			ResultSet result =psALLCategory.executeQuery();
		
				PrintWriter out=response.getWriter();
				out.print("<html>");
				out.print("<body>");
				out.print("<table border='1'>");
				out.print("<tr>");
				out.print("<th>name</th>"); 
				out.print("<th>description</th>"); 
				out.print("<th>Image</th>"); 
				out.print("</tr>");
				while(result.next()){
				    out.println("<tr>");
				    
				    // Category Name Link
				    out.println("<td><a href='products?categoryid=" + result.getInt("categoryid") + "'>" 
				                + result.getString("categoryname") + "</a></td>");
				    
				    // Category Description
				    out.println("<td>" + result.getString("catergorydescription") + "</td>");
				    
				    // Category Image (Fixed the src attribute quotes)
				    out.println("<td><img src='image/" + result.getString("categoryImageUrl") + "' height='80px' width='80px'/></td>");
				    
				    out.println("</tr>");
				}
				
				out.print("</table>");
				out.print("</body>");
				out.print("</html>");
		
			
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
