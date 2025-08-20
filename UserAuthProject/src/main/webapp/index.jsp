<%@ page import="com.example.dao.UserDAO,com.example.model.User" %>
<html>
<body>
<h2>Login</h2>
<form method="post">
Username: <input type="text" name="username"/> <br/>
Password: <input type="password" name="password"/> <br/>
<input type="submit" value="Login"/>
</form>
<a href="register.jsp">Register Here</a>
<%
if(request.getMethod().equalsIgnoreCase("POST")) {
String uname = request.getParameter("username");
String pass = request.getParameter("password");

User user = new User(uname, pass);
UserDAO dao = new UserDAO();
if(dao.loginUser(user)) {
session.setAttribute("username", uname);
response.sendRedirect("welcome.jsp");
} else {
out.println("<p style='color:red'>Invalid

Credentials</p>");

}
}
%>
</body>         
</html>