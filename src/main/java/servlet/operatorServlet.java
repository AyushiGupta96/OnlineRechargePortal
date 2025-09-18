package servlet;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Calendar;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.PlanDao;
import Dao.operatorDao;
import Model.operator;
import Model.plan;

@WebServlet("/operatorServlet")
public class operatorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
	private operatorDao op;
    public void init()
     {
   op=new operatorDao();
    }
       
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public operatorServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//int decimalExample = Integer.parseInt("20");
		int operator_id = Integer.parseInt("20");
		int operator = Integer.parseInt(request.getParameter("operator_id"));
        String opn = request.getParameter("operator_name");
        String cpm = request.getParameter("company_name");
       
       LocalDate dt= LocalDate.now();
       
        System.out.println(dt);
        
       // String p="\"MM/dd/yyyy HH:mm:ss";
       // DateFormat df=new simpleDateFormat(p);
        int today = Calendar.DATE;
        System.out.println(today);
		String d = String.valueOf(dt);
        
        	operator us1 = new operator();
        	us1.setOperator_id(operator);
        	us1.setOperator_name(opn);
        	us1.setCompany_name(cpm);
        	//us.setPlan_id(no);
        	//us.setPrice(pymt);
        	//us.setDt(d);
          try 
        {
            op.operator(us1);
        }
        catch (Exception e) 
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        response.sendRedirect("MyAccount.jsp");	
	} 

}
