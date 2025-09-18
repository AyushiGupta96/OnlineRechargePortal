package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class operatorDao {
	public int operator(Model.operator o) throws SQLException
	{ 
		int result = 0; 
		Connection con=null;
			
		try
		{

		 Class.forName("com.mysql.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login?useSSL=false", "root", "root");
		System.out.println(con);
		PreparedStatement ps= con.prepareStatement("insert into operator_details(operator_id,operator_name,company_name) values (?,?,?)");
		{
	
		ps.setInt(1,o.getOperator_id());
		ps.setString(2, o.getOperator_name()); 
		ps.setString(3, o.getCompany_name()); 
		//ps.setInt(4, o.getPlan_validity()); 
		//ps.setInt(5, o.getPrice()); 
		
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
}
}
