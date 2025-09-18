package Model;

public class plan {
	private int operator_id;
	private int plan_id;
	private String plan_details;
	private int plan_validity;
	private int price;
	public plan() {
		// TODO Auto-generated constructor stub
	}  
	public plan(int operator_id, int plan_id, String plan_details, int plan_validity, int price) 
	{
		super();
		this.operator_id = operator_id;
		this.plan_id = plan_id;
		this.plan_details= plan_details;
		this.plan_validity = plan_validity;
		this.price = price;
		
	}
	public int getOperator_id() {
		return operator_id;
	}
	public void setOperator_id(int operator_id) {
		this.operator_id = operator_id;
	}
	public int getPlan_id() {
		return plan_id;
	}
	public void setPlan_id(int plan_id) {
		this.plan_id = plan_id;
	}
	public String getPlan_details() {
		return plan_details;
	}
	public void setPlan_details(String plan_details) {
		this.plan_details = plan_details;
	}
	public int getPlan_validity() {
		return plan_validity;
	}
	public void setPlan_validity(int plan_validity) {
		this.plan_validity = plan_validity;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
}
