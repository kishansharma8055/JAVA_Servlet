package com.kishan.crud.views;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kishan.crud.dao.EmployeeDao;
import com.kishan.crud.dao.EmployeeDaoImpl;
import com.kishan.crud.model.Employee;

@WebServlet("/setEmployeeContext")
public class SetEmployeeContext extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao employeeDao = new EmployeeDaoImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String empNoParam = request.getParameter("empNo");
        String action = request.getParameter("action");

        if (empNoParam != null) {
            try {
                int empNo = Integer.parseInt(empNoParam);

                if ("update".equals(action)) {
                    
                    Employee emp = employeeDao.findData(empNo);
                    if (emp != null) {
                        getServletContext().setAttribute("selectedEmployee", emp);
                    }
                } else if ("delete".equals(action)) {
                    
                    boolean deleted = employeeDao.deleteData(empNo);
                    if (deleted) {
                        request.getServletContext().removeAttribute("selectedEmployee");
                    }
                }

               
                response.sendRedirect("list");

            } catch (Exception e) {
                e.printStackTrace(response.getWriter());
            }
        }
    }
}
