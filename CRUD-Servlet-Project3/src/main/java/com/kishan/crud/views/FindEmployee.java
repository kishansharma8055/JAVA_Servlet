package com.kishan.crud.views;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kishan.crud.dao.EmployeeDao;
import com.kishan.crud.dao.EmployeeDaoImpl;
import com.kishan.crud.model.Employee;

public class FindEmployee extends HttpServlet {
	 private EmployeeDao employeeDao = new EmployeeDaoImpl();

	    @Override
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        String empNoParam = request.getParameter("empNo");

	       
	        if (empNoParam == null || empNoParam.isEmpty()) {
	            out.println("<html><body>");
	            out.println("<h2>Enter Employee ID to Delete</h2>");
	            out.println("<form action='deleteEmployee' method='get'>");
	            out.println("Employee ID: <input type='text' name='empNo'/><br/><br/>");
	            out.println("<input type='submit' value='Fetch Employee'/>");
	            out.println("</form>");
	            out.println("</body></html>");
	            try {
		            Integer empNo = Integer.parseInt(empNoParam);
		            Employee emp = employeeDao.findData(empNo);
		            out.println("<html><body>");
		            if (emp == null) {
		                out.println("<h3 style='color:red'>Employee not found with ID: " + empNo + "</h3>");
		                out.println("<a href='deleteEmployee'>Try Again</a>");
		                return;
		            }else {
		            	 out.println("<h2>Delete Employee</h2>");
		 	            out.println("<form action='deleteEmployee' method='post'>");
		 	            out.println("<input type='hidden' name='empNo' value='" + emp.getEmpNo() + "'/>");
		 	            out.println("<p>Are you sure you want to delete this employee?</p>");
		 	            out.println("<b>ID:</b> " + emp.getEmpNo() + "<br/>");
		 	            out.println("<b>Name:</b> " + emp.getEmpName() + "<br/>");
		 	            out.println("<b>Salary:</b> " + emp.getSalary() + "<br/><br/>");	            
		 	            out.println("</form>");
		            }       
		           
		           
		            out.println("<br><a href='list'>Cancel</a>");
		            out.println("</body></html>");

		        } catch (NumberFormatException | ClassNotFoundException | SQLException e) {
		            out.println("<h3 style='color:red'>Invalid Employee ID!</h3>");
		            out.println("<a href='deleteEmployee'>Try Again</a>");
		        }
	            return;
	        }

	        
	    }
}
