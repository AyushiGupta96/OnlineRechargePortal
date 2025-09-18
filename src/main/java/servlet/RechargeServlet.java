package servlet;
import java.time.LocalDate;
import  java.time.LocalDateTime;
import java.io.*;
import java.util.Calendar;
import java.util.Date;
import java.text.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Dao.RechargeDao;
import Dao.UserDao;
import Model.Recharge;

/**
 * Servlet implementation class RechargeServlet
 */
@WebServlet("/RechargeServlet")
public class RechargeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
	private RechargeDao rd;
    public void init()
     {
    	rd=new RechargeDao();
    }
       
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RechargeServlet() {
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
		
        String no = request.getParameter("no");
        String op = request.getParameter("operator");
        String pl= request.getParameter("plan");
        String amt = request.getParameter("amt");
        String pymt = request.getParameter("payment");
       LocalDate dt= LocalDate.now();
       
        System.out.println(dt);
        
       // String p="\"MM/dd/yyyy HH:mm:ss";
       // DateFormat df=new simpleDateFormat(p);
        int today = Calendar.DATE;
        System.out.println(today);
		String d = String.valueOf(dt);
        
        	Recharge us = new Recharge();
        	us.setMoblieno(no);
        	us.setOperator(op);
        	us.setPlan(pl);
        	us.setAmt(amt);
        	us.setPayment(pymt);
        	us.setDt(d);
          try 
        {
            rd.recharge(us);
        }
        catch (Exception e) 
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        response.sendRedirect("MyAccount.jsp");	
	} }
