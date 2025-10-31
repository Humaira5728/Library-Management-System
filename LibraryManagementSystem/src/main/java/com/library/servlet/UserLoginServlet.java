package com.library.servlet;

import com.library.dao.UserDAO;
import com.library.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/userLogin")
public class UserLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();
        User user = dao.validateUser(username, password);
        if (user != null && "User".equalsIgnoreCase(user.getRole())) {
            HttpSession session = request.getSession();
            session.setAttribute("username", user.getUsername());
            session.setAttribute("role", user.getRole());
            response.sendRedirect("userdashboard.jsp");
        } else {
            response.sendRedirect("login_user.jsp?error=invalid");
        }
    }
}
