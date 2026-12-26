package MyPackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
	public static Connection conection() {
		String url = "jdbc:mysql://localhost:3306?";
		String user="root";
		String password = "";
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn =DriverManager.getConnection(url,user,password);
			
		} catch (ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		} 
		return conn;
	}

}
