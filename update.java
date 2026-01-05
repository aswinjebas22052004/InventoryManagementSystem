package UITOUX;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class update {

	public static void main(String[] args) throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("loaded");
		//connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/erp_db","root","root");
		System.out.println("connection done");
		Scanner sc=new Scanner(System.in);
		String q1="UPDATE users set password='aswin@2205' where id=1";
	    Statement smvt=con.createStatement();
	    smvt.execute(q1);	
	    System.out.println("Updation Done");
	}
}
