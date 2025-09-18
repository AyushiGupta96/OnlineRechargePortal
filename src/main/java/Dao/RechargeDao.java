package Dao;
import java.sql.*; 
import java.util.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import Model.Recharge;
import Model.User;
public class RechargeDao {
	public int recharge(Recharge rc) throws SQLException
	{ 
		int result = 0; 
		Connection con=null;
			
		try
		{

		 Class.forName("com.mysql.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/recharge?useSSL=false", "root", "mysqlroot");
		System.out.println(con);
		PreparedStatement ps= con.prepareStatement("insert into rechargeamt(no,operator,plan,amt,payment,days) values (?,?,?,?,?,?)");
		{
	
		ps.setString(1,rc.getMoblieno());
		ps.setString(2, rc.getOperator()); 
		ps.setString(3, rc.getPlan()); 
		ps.setString(4, rc.getAmt()); 
		ps.setString(5, rc.getPayment()); 
		ps.setString(6, rc.getDt()); 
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
