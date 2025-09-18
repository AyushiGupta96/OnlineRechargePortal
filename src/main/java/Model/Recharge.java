package Model;
import Model.User;
import java.lang.*;
import java.util.Date;

import javax.xml.crypto.Data;
public class Recharge {
	private String moblieno;
	private String operator;
	private String plan;
	private String amt;
	private String dt;
	private String payment;
	public String getMoblieno() {
		return moblieno;
	}
	public void setMoblieno(String moblieno) {
		this.moblieno = moblieno;
	}
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	public String getPlan() {
		return plan;
	}
	public void setPlan(String plan) {
		this.plan = plan;
	}
	public String getAmt() {
		return amt;
	}
	public void setAmt(String amt) {
		this.amt = amt;
	}
	public String getPayment() {
		return payment;
	}
	public void setPayment(String payment)
	{
		this.payment = payment;
	}
	public String getDt()
	{
		return dt;
	}
	public void setDt(String dt)
	{
		this.dt = dt;
	}
		
}
