package in.ac.mitmeerut.util;

import java.sql.*;

public class DBConnection {
	
	public static Connection getConnection()throws SQLException
	{
		Connection con = DriverManager.getConnection("jdbc:sqlite:Notices.db");
		return con;
	}
}
