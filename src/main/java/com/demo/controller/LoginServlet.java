package com.demo.controller;



import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.model.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceimpl;
import com.demo.exception.InvalidCredentialException;
import com.demo.exception.LeaveException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private EmployeeService service;

    @Override
    public void init() {
        service = new EmployeeServiceimpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            Employee e = service.login(email, password);

            HttpSession old = request.getSession(false);
            if (old != null) {
                old.invalidate();
            }

            HttpSession session = request.getSession(true);

            session.setAttribute("employeeId", e.getId());
            session.setAttribute("fullname", e.getFullname());
            session.setAttribute("email", e.getEmail());
            session.setAttribute("role", e.getRole());

            session.setMaxInactiveInterval(20 * 60);

            if ("ADMIN".equals(e.getRole())) {
                response.sendRedirect(
                    request.getContextPath() + "/leaves/dashboard"
                );
            } else {
                response.sendRedirect(
                    request.getContextPath() + "/leaves/profile"
                );
            }

        } catch (InvalidCredentialException ex) {

            request.setAttribute("error", ex.getMessage());
            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);

        } catch (LeaveException ex) {

            getServletContext().log("Login failed", ex);
            request.setAttribute("error", "Unable to login.");
            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}
