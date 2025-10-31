package com.library.servletadmin;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.util.DBUtil;

@WebServlet("/updateQuantityServlet")
public class UpdateQuantityServlet extends HttpServlet {
    
    // ✅ Handle GET -> redirect to books page
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("ViewBooks?page=1");
    }

    // ✅ Handle POST -> update quantity
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int bookId = Integer.parseInt(request.getParameter("bookId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            try (Connection conn = DBUtil.getConnection()) {
                String sql = "UPDATE books SET quantity = ?, status = ? WHERE id = ?";
                PreparedStatement ps = conn.prepareStatement(sql);

                String status = (quantity > 0) ? "available" : "borrowed";
                ps.setInt(1, quantity);
                ps.setString(2, status);
                ps.setInt(3, bookId);

                ps.executeUpdate();
            }

            // Redirect back to books page after update
            response.sendRedirect("ViewBooks?page=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2 style='color:red;'>Error: " + e.getMessage() + "</h2>");
        }
    }
}
