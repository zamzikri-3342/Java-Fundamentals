import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCAction {
	
	/*
	 * JDBC 6 steps 
	 * 1. Load JDBC driver 
	 * 2. Establish connection 
	 * 3. Create statement - create SQL query 
	 * 4. Execute SQL query 
	 * 5. Process result - read return rows
	 * 6. Close resources
	 */
	
	public static void main (String [] args) {
		final String url = "jdbc:mysql://localhost:3306/hr_practice";
		final String password = "root";
		final String user = "root";
		final String sql = "SELECT * FROM employees";
		
		try {
			// 2. Establish Connection
			Connection conn = DriverManager.getConnection(url, user, password);
			System.out.println("Connected to Database!!");
			Thread.sleep(3000);
			
			// 3. Create statment for execute
			PreparedStatement ps = conn.prepareStatement(sql);
			
			// 4. Execute SQL query + 5. read return rows
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				System.out.println(rs.getString(1) + ". " + rs.getString("first_name"));
			}

		}
		catch (SQLException e) {
			System.out.println ("Failed to reach Database!!");
		}
		catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
	}
	
}
