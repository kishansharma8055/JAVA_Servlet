package com.kishan.crud.views;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kishan.crud.dao.EmployeeDao;
import com.kishan.crud.dao.EmployeeDaoImpl;
import com.kishan.crud.model.Employee;

@WebServlet("/deleteEmployee")
public class DeleteEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao employeeDao = new EmployeeDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empNoParam = request.getParameter("empNo");

        // ✅ Step 1: If empNo not provided, ask user to enter it
        if (empNoParam == null || empNoParam.isEmpty()) {
            out.println("<html><body>");
            out.println("<h2>Enter Employee ID to Delete</h2>");
            out.println("<form action='deleteEmployee' method='get'>");
            out.println("Employee ID: <input type='text' name='empNo'/><br/><br/>");
            out.println("<input type='submit' value='Fetch Employee'/>");
            out.println("</form>");
            out.println("</body></html>");
            return;
        }

        try {
            int empNo = Integer.parseInt(empNoParam);
            Employee emp = employeeDao.findData(empNo);
            out.println("<html><body>");
            if (emp == null) {
                out.println("<h3 style='color:red'>Employee not found with ID: " + empNo + "</h3>");
                out.println("<a href='deleteEmployee'>Try Again</a>");
                return;
            }

            // ✅ Step 2: Show confirmation form
          
            out.println("<h2>Delete Employee</h2>");
            out.println("<form action='deleteEmployee' method='post'>");
            out.println("<input type='hidden' name='empNo' value='" + emp.getEmpNo() + "'/>");
            out.println("<p>Are you sure you want to delete this employee?</p>");
            out.println("<b>ID:</b> " + emp.getEmpNo() + "<br/>");
            out.println("<b>Name:</b> " + emp.getEmpName() + "<br/>");
            out.println("<b>Salary:</b> " + emp.getSalary() + "<br/><br/>");
            out.println("<input type='submit' value='Delete'/>");
            out.println("</form>");
            out.println("<br><a href='list'>Cancel</a>");
            out.println("</body></html>");

        } catch (NumberFormatException | ClassNotFoundException | SQLException e) {
            out.println("<h3 style='color:red'>Invalid Employee ID!</h3>");
            out.println("<a href='deleteEmployee'>Try Again</a>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empNoParam = request.getParameter("empNo");

        try {
            int empNo = Integer.parseInt(empNoParam);
            boolean deleted = employeeDao.deleteData(empNo);

            if (deleted) {
                out.println("<h3 style='color:green'>Employee deleted successfully!</h3>");
                out.println("<a href='list'>Back to Employee List</a>");
            } else {
                out.println("<h3 style='color:red'>Failed to delete employee with ID: " + empNo + "</h3>");
                out.println("<a href='deleteEmployee'>Try Again</a>");
            }

        } catch (Exception e) {
            out.println("<h3 style='color:red'>Error occurred: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }
}
