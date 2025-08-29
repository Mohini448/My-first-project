package bank;
import java.sql.*;
public class ConnectionFactory {
	//instance variable
	Connection con;
	Statement stmt;
	
	public ConnectionFactory() {
		try {
			//loading the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagement","root","My24@mohini");
			 stmt=con.createStatement();
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	

}
