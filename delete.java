package UITOUX;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class delete {
	public static void main(String[] args) throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("loaded");
		//connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/erp_db","root","root");
		System.out.println("connection done");
		String q1="delete from users where id=2";
	Statement smvt=con.createStatement();
	smvt.execute(q1);
	System.out.println("Deletion Done");
	}
}
