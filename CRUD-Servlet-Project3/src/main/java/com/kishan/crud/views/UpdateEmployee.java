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

@WebServlet("/updateEmployee")
public class UpdateEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao employeeDao = new EmployeeDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empNoParam = request.getParameter("empNo");

       
        if (empNoParam == null || empNoParam.isEmpty()) {
            out.println("<html><body>");
            out.println("<h2>Enter Employee ID to Update</h2>");
            out.println("<form action='updateEmployee' method='get'>");
            out.println("Employee ID: <input type='text' name='empNo'/><br/><br/>");
            out.println("<input type='submit' value='Fetch Employee'/>");
            out.println("</form>");
            out.println("</body></html>");
            return;
        }

        try {
            int empNo = Integer.parseInt(empNoParam);
            Employee emp = employeeDao.findData(empNo);

            if (emp == null) {
                out.println("<h3 style='color:red'>Employee not found with ID: " + empNo + "</h3>");
                out.println("<a href='updateEmployee'>Try Again</a>");
                return;
            }

           
            out.println("<html><body>");
            out.println("<h2>Update Employee</h2>");
            out.println("<form action='updateEmployee' method='post'>");
            out.println("<input type='hidden' name='empNo' value='" + emp.getEmpNo() + "'/>");
            out.println("Name: <input type='text' name='empName' value='" + emp.getEmpName() + "'/><br/><br/>");
            out.println("Salary: <input type='text' name='salary' value='" + emp.getSalary() + "'/><br/><br/>");
            out.println("<input type='submit' value='Update'/>");
            out.println("</form>");
            out.println("</body></html>");

        } catch (NumberFormatException | ClassNotFoundException | SQLException e) {
            out.println("<h3 style='color:red'>Invalid Employee ID!</h3>");
            out.println("<a href='updateEmployee'>Try Again</a>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empNoParam = request.getParameter("empNo");
        String name = request.getParameter("empName");
        String salaryParam = request.getParameter("salary");

        try {
            Integer empNo = Integer.parseInt(empNoParam);
            Double salary = Double.parseDouble(salaryParam);

            Employee emp = new Employee();
            emp.setEmpName(name);
            emp.setEmpNo(empNo);
            emp.setSalary(salary);

            Boolean updated = employeeDao.updateData(emp);

            if (updated) {
                out.println("<h3 style='color:green'>Employee updated successfully!</h3>");
                out.println("<a href='list'>Back to Employee List</a>");
            } else {
                out.println("<h3 style='color:red'>Update failed for Employee No: " + empNo + "</h3>");
                out.println("<a href='updateEmployee'>Try Again</a>");
            }

        } catch (Exception e) {
            out.println("<h3 style='color:red'>Error occurred: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }
}
