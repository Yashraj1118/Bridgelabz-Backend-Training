package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import in.sp.dbconn.DbConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;	
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/Regform")
public class Register extends HttpServlet  {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException {
		 PrintWriter out = null;
		try {
			out = resp.getWriter();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		 String myname=req.getParameter("name1");
	     String myemail=req.getParameter("email1");
	     String mypass=req.getParameter("pass1");
	     String mycity=req.getParameter("city1");
	     
	     try {
	    	 Connection conn=DbConnection.getConnection();
	    	 String inner_sql_query="INSERT INTO register values(?,?,?,?)";
	    	 PreparedStatement ps=conn.prepareStatement(inner_sql_query);
	    	 ps.setString(1, myname);
	    	 ps.setString(2, myemail);
	    	 ps.setString(3, mypass);
	    	 ps.setString(4, mycity);
	    	 
	    	 int count=ps.executeUpdate();
	    	 if(count>0) {
	    		 resp.sendRedirect("login.html");
	    		 
	    	 }
	    	 else {
	    		 out.println("user not registered");
	    		 RequestDispatcher rd=req.getRequestDispatcher("/register.html");
	    		 rd.include(req, resp);
	    		 
	    	 }
	    	 
	     }
	     catch(Exception e) {
	    	 e.printStackTrace();
	     }
	}

}
