package UITOUX;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class create {
	public static void main(String[] args) throws Exception{
	    //Loading and initializing the driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("loaded");
		//connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/erp_db","root","root");
		System.out.println("connection done");
		//create table
		String q1="create table users(id INT PRIMARY KEY,username VARCHAR(50),password VARCHAR(50));";
		Statement stmt=con.createStatement();
		stmt.execute(q1);
		System.out.println("Table is created");
	}
}
