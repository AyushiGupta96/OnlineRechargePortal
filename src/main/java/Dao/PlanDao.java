package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Model.Recharge;

public class PlanDao {
	public int plan(Model.plan p) throws SQLException
	{ 
		int result = 0; 
		Connection con=null;
			
		try
		{

		 Class.forName("com.mysql.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login?useSSL=false", "root", "root");
		System.out.println(con);
		PreparedStatement ps= con.prepareStatement("insert into recharge_plan_details(operator_id,plan_id,plan_details,plan_validity,price) values (?,?,?,?,?)");
		{
	
		ps.setInt(1,p.getOperator_id());
		ps.setString(2, p.getPlan_details()); 
		ps.setInt(3, p.getPlan_id()); 
		ps.setInt(4, p.getPlan_validity()); 
		ps.setInt(5, p.getPrice()); 
		
		result = ps.executeUpdate(); 
		con.close(); 
		return result; 
		}
		}
		catch (Exception message) 
		{ 
			System.out.println(message); 
		} 
        return result;
}}
