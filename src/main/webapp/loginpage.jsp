<%@ page import="java.sql.PreparedStatement"%>
<%@ page import="java.sql.Connection" %>
<%@ page import="java.sql.DriverManager" %>>
 <%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action ='reviewuser.jsp' method= 'post'>
      useName :<input type="text" name="Username"> </br>
      Password: <input type="password" name="password"></input></br>
      name: <input type="text" name="name"></br>
      
      email :<input type="email" name="email"></br>
      <input type="submit">
      
</form>
</body>
</html>