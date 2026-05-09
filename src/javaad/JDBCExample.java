package javaad;
import java.sql.*;

public class JDBCExample {
	public static void main(String[] args) throws Exception{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/studdb","root","1234");
		
		
	}
}
