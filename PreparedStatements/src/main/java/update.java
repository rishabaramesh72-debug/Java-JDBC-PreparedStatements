import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class update {
	public static void main(String[] args) {
		String driver = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/eveningbatch?user=root&password=sql123";
		
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url);
			String query = "update student set contact=? where id=?";
			PreparedStatement pstmt = con.prepareStatement(query);
			Scanner sc = new Scanner(System.in);
			System.out.println("enter id :");
			int id = sc.nextInt();
			System.out.println("enter contact :");
			long contact = sc.nextLong();
			
			pstmt.setLong(1, contact);
			pstmt.setInt(2,  id);
			
			int result = pstmt.executeUpdate();
			if(result != 0) {
				System.out.println("data updated successfully...");
			}
			else {
				System.out.println("data not updated....");
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
