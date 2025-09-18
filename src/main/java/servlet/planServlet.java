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
import Dao.RechargeDao;
import Model.Recharge;
import Model.plan;
@WebServlet("/planServlet")
public class planServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
	private PlanDao p;
    public void init()
     {
   p=new PlanDao();
    }
       
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public planServlet() {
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
		
		int decimalExample = Integer.parseInt("20");
        //String no = request.getParameter("plan_id");
		int pid = Integer.parseInt(request.getParameter("plan_id"));
		int operator = Integer.parseInt(request.getParameter("operator_id"));
        String pl= request.getParameter("plan_details");
        int amt = Integer.parseInt(request.getParameter("plan_validity"));
        int pymt = Integer.parseInt(request.getParameter("price"));
       LocalDate dt= LocalDate.now();
       
        System.out.println(dt);
        
       // String p="\"MM/dd/yyyy HH:mm:ss";
       // DateFormat df=new simpleDateFormat(p);
        int today = Calendar.DATE;
        System.out.println(today);
		String d = String.valueOf(dt);
        
        	plan us1 = new plan();
        	us1.setOperator_id(operator);
        	us1.setPlan_details(pl);
        	us1.setPlan_validity(amt);
        	us1.setPlan_id(pid);
        	us1.setPrice(pymt);
        	//us.setDt(d);
          try 
        {
            p.plan(us1);
        }
        catch (Exception e) 
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        response.sendRedirect("MyAccount.jsp");	
	} 

}
