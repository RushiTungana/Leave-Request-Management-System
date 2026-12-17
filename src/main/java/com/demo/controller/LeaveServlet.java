package com.demo.controller;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.model.LeaveRequest;
import com.demo.service.LeaveService;
import com.demo.service.LeaveServiceimpl;
import com.demo.exception.LeaveException;
import com.demo.exception.LeaveNotFoundException;

@WebServlet("/leaves/*")
public class LeaveServlet extends HttpServlet {

    private LeaveService service;

    @Override
    public void init() {
        service = new LeaveServiceimpl();
    }

    private boolean isAdmin(HttpServletRequest request) {
        return "ADMIN".equals(
            request.getSession(false).getAttribute("role")
        );
    }

    private int getEmployeeId(HttpServletRequest request) {
        return (Integer) request.getSession(false)
                                .getAttribute("employeeId");
    }

    private void showError(HttpServletRequest request,
                           HttpServletResponse response,
                           String message)
            throws ServletException, IOException {

        request.setAttribute("error", message);

        request.getRequestDispatcher("/WEB-INF/views/error.jsp")
               .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getPathInfo();

        try {

            if ("/dashboard".equals(action)) {

                if (!isAdmin(request)) {
                    response.sendError(403);
                    return;
                }

                request.setAttribute("totalLeaves",
                                     service.getTotalLeaves());

                request.setAttribute("pendingLeaves",
                                     service.getPendingLeaves());

                request.getRequestDispatcher(
                    "/WEB-INF/views/dashboard.jsp"
                ).forward(request, response);

            } else if ("/profile".equals(action)) {

                if (isAdmin(request)) {
                    response.sendRedirect(
                        request.getContextPath() + "/leaves/dashboard"
                    );
                    return;
                }

                request.getRequestDispatcher(
                    "/WEB-INF/views/profile.jsp"
                ).forward(request, response);

            } else if ("/list".equals(action)) {

                if (isAdmin(request)) {
                    request.setAttribute("leaves", service.getAllLeaves());
                } else {
                    request.setAttribute("leaves",
                        service.getMyLeaves(getEmployeeId(request)));
                }

                request.getRequestDispatcher(
                    "/WEB-INF/views/leave-list.jsp"
                ).forward(request, response);

            } else if ("/new".equals(action)) {

                if (isAdmin(request)) {
                    response.sendError(403);
                    return;
                }

                request.getRequestDispatcher(
                    "/WEB-INF/views/leave-form.jsp"
                ).forward(request, response);

            } else if ("/edit".equals(action)) {

                if (isAdmin(request)) {
                    response.sendError(403);
                    return;
                }

                int id = Integer.parseInt(
                    request.getParameter("id")
                );

                LeaveRequest leave = service.getLeaveById(id);

                if (leave.getEmployeeId() != getEmployeeId(request) ||
                    !"PENDING".equals(leave.getStatus())) {
                    response.sendError(403);
                    return;
                }

                request.setAttribute("leave", leave);

                request.getRequestDispatcher(
                    "/WEB-INF/views/leave-form.jsp"
                ).forward(request, response);

            } else {

                response.sendError(404);
            }

        } catch (LeaveNotFoundException ex) {

            showError(request, response, ex.getMessage());

        } catch (NumberFormatException ex) {

            showError(request, response, "Invalid leave ID.");

        } catch (LeaveException ex) {

            getServletContext().log("Leave GET error", ex);
            showError(request, response, ex.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getPathInfo();

        try {

            if ("/create".equals(action)) {

                if (isAdmin(request)) {
                    response.sendError(403);
                    return;
                }

                LeaveRequest leave = new LeaveRequest(
                    getEmployeeId(request),
                    request.getParameter("leaveType"),
                    request.getParameter("startDate"),
                    request.getParameter("endDate"),
                    request.getParameter("reason")
                );

                service.applyLeave(leave);

                response.sendRedirect(
                    request.getContextPath() + "/leaves/list"
                );

            } else if ("/update".equals(action)) {

                if (isAdmin(request)) {
                    response.sendError(403);
                    return;
                }

                LeaveRequest leave = new LeaveRequest(
                    getEmployeeId(request),
                    request.getParameter("leaveType"),
                    request.getParameter("startDate"),
                    request.getParameter("endDate"),
                    request.getParameter("reason")
                );

                leave.setId(Integer.parseInt(
                    request.getParameter("id")
                ));

                service.updateLeave(leave);

                response.sendRedirect(
                    request.getContextPath() + "/leaves/list"
                );

            } else if ("/delete".equals(action)) {

                if (isAdmin(request)) {
                    response.sendError(403);
                    return;
                }

                int id = Integer.parseInt(
                    request.getParameter("id")
                );

                service.deleteLeave(id, getEmployeeId(request));

                response.sendRedirect(
                    request.getContextPath() + "/leaves/list"
                );

            } else if ("/approve".equals(action) ||
                       "/reject".equals(action)) {

                if (!isAdmin(request)) {
                    response.sendError(403);
                    return;
                }

                int id = Integer.parseInt(
                    request.getParameter("id")
                );

                String remarks = request.getParameter("remarks");

                if ("/approve".equals(action)) {
                    service.approveLeave(id, remarks);
                } else {
                    service.rejectLeave(id, remarks);
                }

                response.sendRedirect(
                    request.getContextPath() + "/leaves/list"
                );

            } else {

                response.sendError(404);
            }

        } catch (LeaveNotFoundException ex) {

            showError(request, response, ex.getMessage());

        } catch (NumberFormatException ex) {

            showError(request, response, "Invalid leave ID.");

        } catch (LeaveException ex) {

            getServletContext().log("Leave POST error", ex);
            showError(request, response, ex.getMessage());
        }
    }
}

