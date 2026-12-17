package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.model.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceimpl;
import com.demo.exception.DuplicateEmailException;
import com.demo.exception.LeaveException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private EmployeeService service;

    @Override
    public void init() {
        service = new EmployeeServiceimpl();
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        Employee e = new Employee(
            req.getParameter("fullname"),
            req.getParameter("email"),
            req.getParameter("password"),
            req.getParameter("contact"),
            req.getParameter("department")
        );

        try {

            service.register(e);

            res.sendRedirect(
                req.getContextPath() + "/login.jsp?registered=1"
            );

        } catch (DuplicateEmailException ex) {

            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/register.jsp")
               .forward(req, res);

        } catch (LeaveException ex) {

            getServletContext().log("Registration failed", ex);
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/register.jsp")
               .forward(req, res);
        }
    }
}

