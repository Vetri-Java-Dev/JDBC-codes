package demoJDBC;

import java.lang.classfile.instruction.ReturnInstruction;
import java.security.Identity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InsertDemo {
	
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
			
			String query="insert into student(id,name) values(?,?)";
			PreparedStatement statement=con.prepareStatement(query);
			
			statement.setInt(1, 2);
			statement.setString(2, "Vignesh");
			
			int rowAffected =statement.executeUpdate();
		
			if(rowAffected>0)System.out.println("Inserted.");
			
			con.close();
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
