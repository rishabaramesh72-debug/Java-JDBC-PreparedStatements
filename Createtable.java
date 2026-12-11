import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Createtable {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/eveningbatch";
		String user = "root";
		String password = "sql123";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url, user, password);
			Statement stmt = con.createStatement();
			String query = "create table student(id int primary key auto_increment, name varchar(50) not null, email varchar(50) not null unique, Contact bigint)";
			stmt.execute(query);
			System.out.println("Table created");
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
