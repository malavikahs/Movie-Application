package com.malavika;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getCon() throws ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=null;
		try {
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/dbname","root","Malu@2005");
		}
		catch(Exception e) {
			
		}
		return con;
	}
}
