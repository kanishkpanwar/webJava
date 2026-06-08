package org.login;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AddCookie
 */
@WebServlet("/AddCookie")
public class AddCookie extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  Cookie objcookie=new Cookie("last visited","789548795");
		  objcookie.getDomain();
		  objcookie.setMaxAge(500);
		  response.addCookie(objcookie);
		  response.getWriter().println("added cookie");
		
	}

	private static final long serialVersionUID = 1L;

}
