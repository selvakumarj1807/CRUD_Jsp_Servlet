package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnect {
	static Connection connection = null;
	
	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection =
		       DriverManager.getConnection(
		    		   "jdbc:mysql://localhost:3306/course_db",
		               "root",
		               "Admin123");
			
			System.out.println("Database Connected Successfully");

		 
		} catch (SQLException ex) {
		    System.out.println("SQLException: " + ex.getMessage());
		    System.out.println("SQLState: " + ex.getSQLState());
		    System.out.println("VendorError: " + ex.getErrorCode());
		}
		
		return connection;
	}
	
	public static void main(String[] args) {

	    try {
	        Connection con = getConnection();

	        if (con != null && !con.isClosed()) {
	            System.out.println("Database Connected Successfully!");
	        } else {
	            System.out.println("Database Connection Failed!");
	        }

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
}