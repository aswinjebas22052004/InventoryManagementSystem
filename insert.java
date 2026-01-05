package UITOUX;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.*;

public class insert {
	public static void main(String[] args) throws Exception{
	    //Loading and initializing the driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("loaded");
		//connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/erp_db","root","root");
		System.out.println("connection done");
	//insert data
	Scanner sc=new Scanner(System.in);
	String q2="INSERT INTO users (id, username, password) VALUES (?, ?, ?);";
	System.out.println("Enter user id :");
	int a=sc.nextInt();
	System.out.println("Enter username :");
	String b=sc.next();
	System.out.println("Enter password :");
	String c=sc.next();
	PreparedStatement pmst1=con.prepareStatement(q2);
	pmst1.setInt(1, a);
	pmst1.setString(2, b);
	pmst1.setString(3,c);
	pmst1.execute();
	System.out.println("Insertion Completed");
	
	}
}
