package JDBC;
import java.sql.*;

public class Prepared_stmt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Connection c = JdbcConnection.getcon();
//			Statement stmt = c.createStatement();
//			
//			String sql="select ename,sal from emp";
//			
//			ResultSet rs = stmt.executeQuery(sql);
//			
//			while(rs.next()) {
//				System.out.println("name= "+rs.getString("ename")+" sal= "+rs.getFloat("sal"));
//			}
			
//			PreparedStatement stmt = c.prepareStatement("select * from emp where empno=?");
//			stmt.setInt(1, 7369);
//			ResultSet rs = stmt.executeQuery();
//			
//		while(rs.next()) {
//				System.out.println(rs.getInt("empno")+" name: "+rs.getString("ename"));
// 		}
			

//------------------------------------------------------prepare stmt----------------------------------------------------------------
			PreparedStatement ps = c.prepareStatement("select * from emp where empno=? and ename=?");
			ps.setInt(1, 7369);
			ps.setString(2, "SMITH");
			
			ResultSet rs = ps.executeQuery();
			
			
			while(rs.next()) {
				System.out.println("id= "+rs.getInt("empno")+" name="+rs.getString("ename") );
			}
			
			
			
			
			
			
			
//			CallableStatement call = c.prepareCall("{call GetStudentDetails()}");
//			call.setInt(1,101);
//			
//			call.registerOutParameter(2, Types.VARCHAR);
//			call.execute();
//			
//			System.out.println("proc executed");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

class JdbcConnect{
	public static Connection conn=null;
	public static Connection getcon() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url="jdbc:mysql://localhost:3306/scott";
			String user="root";
			String password="root";
			
			conn=DriverManager.getConnection(url, user, password);
			System.out.println("connection established");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return conn;
		
	}
}

