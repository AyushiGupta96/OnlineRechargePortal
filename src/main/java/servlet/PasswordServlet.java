package servlet;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.UserDao;
import Model.User;
import java.lang.*;
/**
 * Servlet implementation class PasswordServlet
 */
@WebServlet("/PasswordServlet")
public class PasswordServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UserDao ud;
	public void init()
	{
		ud=new UserDao();
	}
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PasswordServlet() {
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
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String un=request.getParameter("uname");
		String npwd=request.getParameter("npwd");
		String cnpwd=request.getParameter("cnpwd");
		
		User u=new User();
		u.setUsername(un);
		if(npwd.toString().equals(cnpwd.toString()))
		{
		u.setPassword(cnpwd);
		}
		else
		{
			System.out.println("Password is incorrect.");
		}
		   try 
	        {
	           ud.updateUser(u);
	        }
	        catch (Exception e) 
	        {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	        response.sendRedirect("MyAccount.jsp");	
	}
}
 
