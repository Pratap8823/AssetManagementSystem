package com.assetmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection 
{
	 private static final String URL="jdbc:oracle:thin:@localhost:1521:xe";
	    private static final String USER="system";
	    private static final String PASSWORD="manager";

	    static
	    {
	        try
	        {
	            Class.forName("oracle.jdbc.driver.OracleDriver");
	        }
	        catch (ClassNotFoundException e)
	        {
	            // TODO Auto-generated catch block
	            System.err.println("Oracle JDBC Driver not found. Please add ojdbc.jar to classpath.");
	            e.printStackTrace();
	        }
	    }

	    public static Connection getConnection() throws SQLException
	    {
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    }
}
