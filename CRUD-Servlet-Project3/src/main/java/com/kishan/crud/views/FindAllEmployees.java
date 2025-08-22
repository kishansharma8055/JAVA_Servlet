package com.kishan.crud.views;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kishan.crud.dao.EmployeeDao;
import com.kishan.crud.dao.EmployeeDaoImpl;
import com.kishan.crud.model.Employee;

@WebServlet("/list")
public class FindAllEmployees extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao employeeDao = new EmployeeDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            List<Employee> employees = employeeDao.findAll();
            Employee empToUpdate = (Employee) getServletContext().getAttribute("selectedEmployee");

            out.println("<html><head><title>Employee List</title>");
            out.println("<style>");
            out.println("body {font-family: Arial, sans-serif; background: #f4f7f9; margin:0; padding:20px;}");
            out.println("h2 {text-align:center; color:#2193b0;}");
            out.println("a.btn {display:inline-block; margin:10px 0; padding:10px 20px; background:#2193b0; color:white; text-decoration:none; border-radius:6px;}");
            out.println("a.btn:hover {background:#17687e;}");
            out.println("table {width:80%; margin:20px auto; border-collapse:collapse; background:white; box-shadow:0 4px 8px rgba(0,0,0,0.1); border-radius:8px; overflow:hidden;}");
            out.println("th, td {padding:12px 15px; text-align:center; border-bottom:1px solid #ddd;}");
            out.println("th {background:#2193b0; color:white;}");
            out.println("tr:hover {background:#f1f1f1;}");
            out.println("input[type=submit] {padding:6px 12px; margin:2px; border:none; border-radius:5px; cursor:pointer;}");
            out.println("input[value=Update] {background:#4CAF50; color:white;}");
            out.println("input[value=Delete] {background:#f44336; color:white;}");
            out.println("input[value=Save] {background:#2193b0; color:white; padding:8px 16px;}");
            out.println("form.inline {display:inline;}");
            out.println("</style>");
            out.println("</head><body>");

            out.println("<h2>Employee List</h2>");
           
           
            out.println("<table>");
            out.println("<tr><th>Emp No</th><th>Name</th><th>Salary</th><th>Actions</th></tr>");

            for (Employee emp : employees) {
                out.println("<tr>");
                out.println("<td>" + emp.getEmpNo() + "</td>");
                out.println("<td>" + emp.getEmpName() + "</td>");
                out.println("<td>" + emp.getSalary() + "</td>");

                out.println("<td>"
                        + "<form class='inline' action='setEmployeeContext' method='post'>"
                        + "<input type='hidden' name='empNo' value='" + emp.getEmpNo() + "'/>"
                        + "<input type='hidden' name='action' value='update'/>"
                        + "<input type='submit' value='Update'/>"
                        + "</form>"

                        + "<form class='inline' action='setEmployeeContext' method='post'>"
                        + "<input type='hidden' name='empNo' value='" + emp.getEmpNo() + "'/>"
                        + "<input type='hidden' name='action' value='delete'/>"
                        + "<input type='submit' value='Delete'/>"
                        + "</form>"
                        + "</td>");
                out.println("</tr>");

               
                if (empToUpdate != null && empToUpdate.getEmpNo() == emp.getEmpNo()) {
                    out.println("<tr><td colspan='4'>");
                    out.println("<form action='updateEmployee' method='post'>");
                    out.println("<input type='hidden' name='empNo' value='" + empToUpdate.getEmpNo() + "'/>");
                    out.println("Name: <input type='text' name='empName' value='" + empToUpdate.getEmpName() + "' style='padding:5px; margin:5px;'/> ");
                    out.println("Salary: <input type='text' name='salary' value='" + empToUpdate.getSalary() + "' style='padding:5px; margin:5px;'/> ");
                    out.println("<input type='submit' value='Save'/>");
                    out.println("</form>");
                    out.println("</td></tr>");
                }
            }

            out.println("</table>");
            out.println("<a href='index.html'> Back </a>");
            out.println("</body></html>");

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
