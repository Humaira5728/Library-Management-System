package com.library.servletadmin;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.util.DBUtil;

@WebServlet("/addBookServlet")
public class AddBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        try (Connection conn = DBUtil.getConnection()) {
            // Default status will be available if quantity > 0
            String sql = "INSERT INTO books (title, author, status, quantity) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, quantity > 0 ? "available" : "borrowed");
            ps.setInt(4, quantity);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                response.sendRedirect("ViewBooks?page=1");
            } else {
                response.getWriter().println("<h2 style='color:red;'>❌ Failed to add book</h2>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2 style='color:red;'>Error: " + e.getMessage() + "</h2>");
        }
    }
}
