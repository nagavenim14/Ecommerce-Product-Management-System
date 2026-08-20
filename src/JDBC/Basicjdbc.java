package JDBC;
import java.sql.*;
public class Basicjdbc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/scott", "root","root");
			System.out.println("Connection established" +conn);
			
			String sql="Create table test1(id int(4) primary key, name varchar(40))";
			Statement stmt = conn.createStatement();
			stmt.executeUpdate(sql);
			
			System.out.println("Query executed");
			
			conn.close();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
