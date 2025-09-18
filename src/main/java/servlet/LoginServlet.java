package servlet;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.LoginDao;
import Dao.UserDao;
import Model.User;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private LoginDao ud;
    public void init()
     {
    	ud=new LoginDao();
    }
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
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
				
		    String username= request.getParameter("user");
		    String pwd = request.getParameter("pass");
		    User u = new User();
	        /*if(username.contains("@"))
	       {
	        	u.setEmail(username);
	       }
	       else 
	       {
	    	   u.setMobile(username);   
	       }*/
		    u.setUsername(username);
	        u.setPassword(pwd);
	        try 
	        {
	            ud.LoginUser(u);
	        }
	        catch (Exception e) 
	        {
	            e.printStackTrace();
	        }
	        if(u==null)
	        	response.sendRedirect("frontPage.jsp");
	        if(u!=null)
	        
	        response.sendRedirect("MyAccount.jsp");		
	} 
}
