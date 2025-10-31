package com.library.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/navigate")
public class NavigateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String role = request.getParameter("role");

        if (role != null) {
            if ("admin".equalsIgnoreCase(role)) {
                response.sendRedirect("loginAdmin.jsp"); // Make sure this file exists in WebContent
            } else if ("user".equalsIgnoreCase(role)) {
                response.sendRedirect("register.jsp");
            } else {
                response.sendRedirect("home.jsp");
            }
        } else {
            response.sendRedirect("home.jsp");
        }
    }
}
