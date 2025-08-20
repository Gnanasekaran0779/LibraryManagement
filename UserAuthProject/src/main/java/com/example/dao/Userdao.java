package com.example.dao;
import java.sql.*;
import com.example.model.User;
public class UserDAO {
// Change DB details according to your system
private static final String URL =
"jdbc:mysql://localhost:3306/userdb";
private static final String USER = "root"; // your MySQL
username
private static final String PASS = "root"; // your MySQL
password
// Register user
public boolean registerUser(User user) {
boolean status = false;
try {
// Load MySQL driver
Class.forName("com.mysql.cj.jdbc.Driver");
// Get connection

Connection con = DriverManager.getConnection(URL, USER,

PASS);

// Prepare query
String sql = "INSERT INTO users(username, password) VALUES

(?, ?)";

PreparedStatement ps = con.prepareStatement(sql);
ps.setString(1, user.getUsername());
ps.setString(2, user.getPassword());
int rows = ps.executeUpdate();
if (rows > 0) {
status = true; // successfully inserted
}
// Close connection
ps.close();
con.close();
} catch (SQLIntegrityConstraintViolationException e) {
System.out.println("❌ Username already exists!");
} catch (Exception e) {
e.printStackTrace();
}
return status;
}
// Login user
public boolean loginUser(User user) {
boolean status = false;
try {
// Load MySQL driver
Class.forName("com.mysql.cj.jdbc.Driver");
// Get connection
Connection con = DriverManager.getConnection(URL, USER,

PASS);

// Prepare query

String sql = "SELECT * FROM users WHERE username=? AND

password=?";

PreparedStatement ps = con.prepareStatement(sql);
ps.setString(1, user.getUsername());
ps.setString(2, user.getPassword());
ResultSet rs = ps.executeQuery();
status = rs.next(); // true if row exists
// Close connection
rs.close();
ps.close();
con.close();
} catch (Exception e) {
e.printStackTrace();
}
return status;
}
}