package servlet;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.User;
import Dao.UserDao;
@WebServlet("/AddServlet")
public class AddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDao ud;
    public void init()
     {
    	ud=new UserDao();
    }
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddServlet() {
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
		// TODO Auto-generated method stub
		
		String fname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String no= request.getParameter("mobileno");
        String uname = request.getParameter("user");
        String pwd = request.getParameter("pass");
       // System.out.println(no);
        User u = new User();
      
        u.setFname(fname);
        u.setEmail(email);
        u.setMobile(no);
        u.setUsername(uname);
        u.setPassword(pwd);
        try 
        {
            ud.addUser(u);
        }
        catch (Exception e) 
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        response.sendRedirect("MyAccount.jsp");		
		//doGet(request, response);
	}
 

}
