package demoJDBC;

import java.lang.classfile.instruction.ReturnInstruction;
import java.security.Identity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateDemo {
	
	public static Connection getConnection() {
		
		Connection connection=null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","vetri@1234");
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return connection;
	}
	
	public static void main(String[] args) {
		
		try {
			
			Connection con=getConnection();
			
			String query="update student set name=? where id = ? ";
			PreparedStatement statement=con.prepareStatement(query);
			
			statement.setString(1, "Vetrivel");
			statement.setInt(2, 1);
			
			int rowAffected =statement.executeUpdate();
		
			if(rowAffected>0)System.out.println("Updated.");
			
			con.close();
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}

