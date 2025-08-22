package com.kishan.crud.views;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addEmployee")
public class AddEmployee extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='ISO-8859-1'>");
        out.println("<title>Add Employee</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background: #f4f7f8; margin: 0; padding: 0; display: flex; justify-content: center; align-items: center; height: 100vh; }");
        out.println(".container { background: #fff; padding: 30px 40px; border-radius: 12px; box-shadow: 0 4px 10px rgba(0,0,0,0.15); width: 350px; }");
        out.println("h2 { text-align: center; margin-bottom: 20px; color: #333; }");
        out.println("form { display: flex; flex-direction: column; gap: 15px; }");
        out.println("label { font-weight: bold; color: #444; }");
        out.println("input[type='text'] { padding: 10px; border: 1px solid #ccc; border-radius: 8px; font-size: 14px; width: 100%; }");
        out.println("input[type='submit'] { background: #007bff; color: white; border: none; padding: 12px; border-radius: 8px; font-size: 16px; cursor: pointer; transition: 0.3s; }");
        out.println("input[type='submit']:hover { background: #0056b3; }");
        out.println("a { display: block; text-align: center; margin-top: 15px; text-decoration: none; color: #007bff; font-weight: bold; }");
        out.println("a:hover { text-decoration: underline; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>Add New Employee</h2>");
        out.println("<form method='get' action='users'>");
        out.println("<input type='hidden' name='action' value='create'/>");

        out.println("<label for='empNo'>Employee No:</label>");
        out.println("<input type='text' id='empNo' name='empNo' required/>");

        out.println("<label for='empName'>Employee Name:</label>");
        out.println("<input type='text' id='empName' name='empName' required/>");

        out.println("<label for='salary'>Salary:</label>");
        out.println("<input type='text' id='salary' name='salary' required/>");

        out.println("<input type='submit' value='Save'/>");
        out.println("</form>");
        out.println("<a href='list'>⬅ Back to List</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
