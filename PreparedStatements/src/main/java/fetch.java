import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class fetch {
	public static void main(String[] args) {
		String driver = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/eveningbatch?user=root&password=sql123";
		
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url);
			String query = "select * from student where id = ?";
			PreparedStatement pstmt = con.prepareStatement(query);
			Scanner sc = new Scanner(System.in);
			System.out.println("enter id :");
			int id = sc.nextInt();
			
			pstmt.setInt(1,  id);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				System.out.println("i"
						+ ""
						+ ""
						+ "d :" + rs.getInt("id"));
				System.out.println("name :" + rs.getString("name"));
				System.out.println("email :" + rs.getString("email"));
				System.out.println("contact :" + rs.getLong("contact"));
			}
			else {
				System.out.println("data not found by given id : " + id);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
