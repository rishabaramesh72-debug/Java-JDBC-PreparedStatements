import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Insert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String driver = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/eveningbatch?user=root&password=sql123";
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url);
			String query = "insert into student values(?,?,?,?)";
			PreparedStatement pstmt = con.prepareStatement(query);
			Scanner sc = new Scanner(System.in);
			System.out.println("enter id :");
			int id = sc.nextInt();
			System.out.println("enter name :");
			sc.nextLine();
			String name = sc.nextLine();			
			System.out.println("enter email :");
			String email = sc.nextLine();			
			System.out.println("enter contact :");
		    long contact = sc.nextLong();
		    
		    pstmt.setInt(1,  id);
		    pstmt.setString(2, name);
		    pstmt.setString(3, email);
		    pstmt.setLong(4, contact);

		    
		    //pstmt.execute();
		    int result = pstmt.executeUpdate();
		    if(result!=0) {
		    	System.out.println("data inserted successfully....");
		    }else {
		    	System.out.println("something wents wrong");
		    }
		    
		    con.close();
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
