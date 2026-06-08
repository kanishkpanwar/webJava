package org.login;

import jakarta.servlet.ServletConfig;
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
import java.sql.SQLException;

// 🔗 Match this exactly with your form action name!
@WebServlet("/Addproducts") 
public class Addproducts extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private String dbUrl;
    private String dbUser;
    private String dbPassword;

    @Override
    public void init(ServletConfig config) throws ServletException {
      //  super.init(config);
        this.dbUrl = "jdbc:mysql://localhost/webjava";
        this.dbUser = "root";
        this.dbPassword = "cdac";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ServletException("Driver issue", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	response.setContentType("text/html"); // Step 1: Label the package type
    	PrintWriter out = response.getWriter(); // Step 2: Open the package stream
    	
    	 
     // the html page from name sending text to the java servlet  and 
        //the get value in string from html to java code if this is mismatch then it return the null 
        String catIdParam = request.getParameter("categoryid");
        String pNameParam = request.getParameter("productname");
        String pDescParam = request.getParameter("productdescription");
        String pImgParam = request.getParameter("productImageUrl");
        String pPriceParam = request.getParameter("productprice");
 //*****************connection should come in init method and for data base *******************************//
        try (Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword)) {
            // Updated columns matching your schema screenshot exactly (camelCase check)
            String sql = "INSERT INTO products (categoryId, productDescription, productImageUrl, productName, productPrice) VALUES (?, ?, ?, ?, ?)";
            
            try (PreparedStatement psInsert = connection.prepareStatement(sql)) {
                psInsert.setInt(1, Integer.parseInt(catIdParam));
                psInsert.setString(2, pDescParam);
                psInsert.setString(3, pImgParam);
                psInsert.setString(4, pNameParam);
                psInsert.setFloat(5, Float.parseFloat(pPriceParam));

                int rowsAffected = psInsert.executeUpdate();

                if (rowsAffected > 0) {
                    // Send them straight back to view the live product grid!
                    response.sendRedirect("products?categoryid=" + catIdParam);
                } else {
                    out.println("<h3>Error updating schema rows.</h3>");
                }
            }
        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            out.println("<h3>Backend Error: " + e.getMessage() + "</h3>");
        }
    }
}