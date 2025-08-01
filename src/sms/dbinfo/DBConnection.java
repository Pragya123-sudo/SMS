package sms.dbinfo;
import java.sql.*;
public class DBConnection {
	private static Connection con;
	public static Connection openConnection()
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");//factory Method -> create object
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/sms_db","root","root");
		}
		//connection string/URL
		//1)protocol
		//2)localhost:name of TP address of the machine where DB has been installed
		//3306 portNumber of DB -> request listen
		catch(ClassNotFoundException|SQLException cse)
		{
			System.out.println(cse);
		}
		return con;
	}
//	public static void main(String[] args) {
//		Connection con=openConnection();
//		System.out.println(con);
//	}
}