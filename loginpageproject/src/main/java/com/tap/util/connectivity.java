package com.tap.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connectivity {
	private static String url="jdbc:mysql://localhost:3306/signin";
	private static String uname="root";
	private static String password="Sandy@2004";

	public static Connection connection()
	{
		Connection connection=null;
	
try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	 connection=DriverManager.getConnection(url, uname, password);

		
	
} catch (ClassNotFoundException e) {
	e.printStackTrace();
} catch (SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
return connection;
	}

}
