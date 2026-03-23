package demoJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DbConnection {
	
	public static Connection getConnection() {
		
		Connection connection=null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/toursystem","root","vetri@1234");
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return connection;
	}
	
	public static void main(String[] args) {
		
		try {
			
			Connection con=getConnection();
			
			String query="select * from tour_package";
			PreparedStatement statement=con.prepareStatement(query);
			
			ResultSet set=statement.executeQuery();
			
			while(set.next()) {
				System.out.println("Package Id : "+set.getInt(1)+"  Package destination : "+set.getString(2));
			}
			
			con.close();
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
