package Dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Model.User;
public class LoginDao {
	public int Loginadmin (User user)throws SQLException
	{
		Connection con=null;
		PreparedStatement ps=null;
		 String un=user.getUsername();
		 String pw=user.getPassword();
		int r=0;
		
		try
		{
		 Class.forName("com.mysql.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/recharge?useSSL=false", "root", "root");
		 System.out.println(con);
		 PreparedStatement p=con.prepareStatement("select * from register where uname=? ,pwd=?"); 
		  ResultSet rs=p.executeQuery();

		 while (rs.next()) 
		 {
		 	if ((rs.getString(1).equals(un))&&(rs.getString(3).equals(pw)))
		 		{
		 		return r;
		 		}	 
		 }
		}
		  catch(SQLException e)
		  {
		   e.printStackTrace();
		   	return r; 	
		  } 
		  catch (ClassNotFoundException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	 return r;		
	}

	
	public int LoginUser (User user)throws SQLException
	{
		Connection con=null;
		PreparedStatement ps=null;
		 String un=user.getUsername();
		 String pw=user.getPassword();
		int r=0;
		
		try
		{
		 Class.forName("com.mysql.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/recharge?useSSL=false", "root", "mysqlroot");
		 System.out.println(con);
		 PreparedStatement p=con.prepareStatement("select * from register where uname=? ,pwd=?"); 
		  ResultSet rs=p.executeQuery();

		 while (rs.next()) 
		 {
		 	if ((rs.getString(1).equals(un))&&(rs.getString(3).equals(pw)))
		 		{
		 			return r;
		 		}	 
		 }
		}
		  catch(SQLException e)
		  {
		   e.printStackTrace();
		   System.out.println(r);
		 	return r; 	
		  } 
		  catch (ClassNotFoundException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(r);
		 return r;		
}}
