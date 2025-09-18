package Model;

public class operator {
	private int operator_id;
	public int getOperator_id() {
		return operator_id;
	}
	public void setOperator_id(int operator_id) {
		this.operator_id = operator_id;
	}
	public String getOperator_name() {
		return operator_name;
	}
	public void setOperator_name(String operator_name) {
		this.operator_name = operator_name;
	}
	public String getCompany_name() {
		return company_name;
	}
	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}
	private String operator_name;
	private String company_name;
	
	public operator(int operator_id, String operator_name, String company_name) 
	{
		super();
		this.operator_id = operator_id;
		this.operator_name = operator_name;
		this.company_name = company_name;
		
	}
	public operator() {
		// TODO Auto-generated constructor stub
	}  
	
}
