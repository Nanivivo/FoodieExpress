package com.tap.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String URL="jdbc:mysql://localhost:3306/fooddeliveryapplication";
	private static final String USERNAME="root";
	private static final String PASSWORD="Raju@1234";
	private static Connection connection;
	
	  
	  public static Connection getConnection() {
      try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		connection=DriverManager.getConnection(URL,USERNAME,PASSWORD);
	  } catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	  }
       	
	 catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
       
     return connection; 
	  }
      
}
