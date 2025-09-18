package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Model.FeedBack;
import Model.User;

public class adminDao {
	public int addUser(User user) throws SQLException
	{ 
		int result = 0; 
		
		Connection con=null;
		try
		{

		 Class.forName("com.mysql.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login?useSSL=false", "root", "root");
		System.out.println(con);
		PreparedStatement ps= con.prepareStatement("insert into user_details(user_id,mobile_no,full_name,username,password) values (?,?,?,?,?)");
		{
	    System.out.println(ps);
		ps.setInt(1,user.getId());
		ps.setString(2, user.getFname()); 
		ps.setString(3, user.getEmail()); 
		ps.setString(4, user.getMobile()); 
		ps.setString(5, user.getUsername()); 
		ps.setString(6, user.getPassword()); 
		result = ps.executeUpdate(); 
		con.close(); 
		System.out.println(result);
		return result;
		}
		}
		catch (Exception message) 
		{ 
			System.out.println(message); 
		} 
		System.out.println(result);
        return result;
	} 
	public  int updateUser(User user) 
		throws SQLException 
	{ 
		int result = 0; 
		Connection connect = null; 
			PreparedStatement preparedStatement			
			= connect.prepareStatement( "update user_details set username=?,password=? where username=?"); 
		preparedStatement.setString(1, user.getUsername()); 
		preparedStatement.setString(2, user.getPassword()); 
		result = preparedStatement.executeUpdate(); 
		
		connect.close(); 
		return result; 
	} 
	
	public int deleteUser(int id) throws SQLException 
	{ 
		int result = 0; 
		Connection connect =null; 
		PreparedStatement preparedStatement 
		
		
			= connect.prepareStatement( "delete from user_details where username =?"); 
		preparedStatement.setInt(1, id); 
		result = preparedStatement.executeUpdate(); 
		connect.close(); 
		
		return result; 
	} 
	
	public  int savemsg(FeedBack fb)throws SQLException
	{
         int result = 0; 
		
		Connection con=null;
		try
		{
		 Class.forName("com.mysql.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login?useSSL=false", "root", "root");
		 System.out.println(con);
		 PreparedStatement ps= con.prepareStatement("insert into feedback(un,msg) values (?,?)");
		{
	     System.out.println(ps);
		ps.setString(1, fb.getUsername()); 
		ps.setString(2, fb.getMsg()); 
		result = ps.executeUpdate(); 
		con.close(); 
		System.out.println(result);
		return result;
		}
		}
		catch (Exception message) 
		{ 
			System.out.println(message); 
		} 
		System.out.println(result);
        return result;
	}
	public void adminDao(User u) {
		// TODO Auto-generated method stub
		
	} 
}
