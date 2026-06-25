package utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connector {

	public static  Connection connector_method (){
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "User@123");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
	}

}
