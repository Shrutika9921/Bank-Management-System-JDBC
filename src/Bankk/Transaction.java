package Bankk;
import java.sql.*;
public class Transaction 
{
		private static final String url = "jdbc:mysql://localhost:3306/bankdb";
		private static final String user = "root";
		private static final String password = "Mrunali@123";
		public static Connection getConnection() throws SQLException
		{
			return DriverManager.getConnection(url, user, password);
		}
	}

