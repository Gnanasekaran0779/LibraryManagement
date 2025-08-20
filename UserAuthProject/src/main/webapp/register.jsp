<%@ page import="com.example.dao.UserDAO,com.example.model.User" %>
<html>
<body>
<h2>Register</h2>
<form method="post">
Username: <input type="text" name="username"/> <br/>
Password: <input type="password" name="password"/> <br/>
<input type="submit" value="Register"/>
</form>
<a href="index.jsp">Back to Login</a>
<%
if(request.getMethod().equalsIgnoreCase("POST")) {
String uname = request.getParameter("username");
String pass = request.getParameter("password");
User user = new User(uname, pass);
UserDAO dao = new UserDAO();
if(dao.registerUser(user)) {

out.println("<p style='color:green'>Registration

Successful!</p>");
} else {
out.println("<p style='color:red'>Registration

Failed!</p>");
}
}
%>
</body>
</html>