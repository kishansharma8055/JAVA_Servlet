package com.kishan.crud.controllers;
import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;

import com.kishan.crud.dao.EmployeeDao;
import com.kishan.crud.dao.EmployeeDaoImpl;
import com.kishan.crud.model.Employee;
@WebServlet("/users")
public class EmployeeController extends HttpServlet {
    EmployeeDao employeeDao = new EmployeeDaoImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String choice= request.getParameter("action");
        if (choice == null) {
            response.sendRedirect("list");
            return;
        }

        Employee employee = new Employee();
        try {
            switch (choice) {
                case "create":
                    employee.setEmpNo(Integer.parseInt(request.getParameter("empNo")));
                    employee.setEmpName(request.getParameter("empName"));
                    employee.setSalary(Double.parseDouble(request.getParameter("salary")));
                    employeeDao.addData(employee);
                    break;

                case "update":
                    employee.setEmpNo(Integer.parseInt(request.getParameter("empNo")));
                    employee.setEmpName(request.getParameter("empName"));
                    employee.setSalary(Double.parseDouble(request.getParameter("salary")));
                    employeeDao.updateData(employee);
                    break;

                case "delete":
                    int id = Integer.parseInt(request.getParameter("empNo"));
                    employeeDao.deleteData(id);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.sendRedirect("list"); 
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        doPost(request, response);
    }
}
