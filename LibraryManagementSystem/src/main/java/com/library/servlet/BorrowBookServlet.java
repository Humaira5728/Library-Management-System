package com.library.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/borrowBookServlet")
public class BorrowBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String username = (String) session.getAttribute("username");
        String bookInput = request.getParameter("bookId");

        // ✅ Start HTML with background image
        out.println("<html><head><title>Borrow Book</title>");
        out.println("<style>");
        out.println("body {"
                + "font-family: Arial, sans-serif;"
                + "text-align: center;"
                + "margin-top: 100px;"
                + "background: url('https://wwwaxiellcom.cdn.triggerfish.cloud/uploads/2019/03/special-library.jpg') no-repeat center center fixed;"
                + "background-size: cover;"
                + "color: white;"
                + "}");
        out.println("button {"
                + "padding: 10px 15px;"
                + "margin: 10px;"
                + "border: none;"
                + "border-radius: 5px;"
                + "cursor: pointer;"
                + "background: #333;"
                + "color: white;"
                + "}");
        out.println("</style></head><body>");

        if (bookInput == null || bookInput.trim().isEmpty()) {
            out.println("<h2 style='color:red;'>❌ Please enter a Book ID or Title.</h2>");
            out.println("<br><a href='userdashboard.jsp'><button>Back to Dashboard</button></a>");
            out.println("&nbsp;&nbsp;");
            out.println("<a href='ViewBooks?page=1'><button>Back to View Books</button></a>");
            out.println("</body></html>");
            return;
        }

        int bookId = -1;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", "root", "humaira@1");

            // ✅ Try to parse input as ID
            try {
                bookId = Integer.parseInt(bookInput.trim());
            } catch (NumberFormatException e) {
                // If input is NOT a number, search by title
                PreparedStatement ps = conn.prepareStatement(
                    "SELECT id FROM books WHERE title = ?"
                );
                ps.setString(1, bookInput.trim());
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    bookId = rs.getInt("id");
                } else {
                    out.println("<h2 style='color:red;'>❌ Book not found with Title: " + bookInput + "</h2>");
                    conn.close();
                    out.println("</body></html>");
                    return;
                }
            }

            // ✅ Check if book exists and has quantity > 0
            PreparedStatement checkPs = conn.prepareStatement(
                "SELECT quantity FROM books WHERE id = ?"
            );
            checkPs.setInt(1, bookId);
            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                out.println("<h2 style='color:red;'>❌ Book not found with ID: " + bookInput + "</h2>");
                conn.close();
                out.println("</body></html>");
                return;
            }

            int quantity = rs.getInt("quantity");
            if (quantity <= 0) {
                out.println("<h2 style='color:red;'>❌ No copies available to borrow.</h2>");
                conn.close();
                out.println("</body></html>");
                return;
            }

            // ✅ Insert into borrowed_books
            PreparedStatement insertPs = conn.prepareStatement(
                "INSERT INTO borrowed_books (student_username, book_id, issue_date, due_date) VALUES (?, ?, NOW(), DATE_ADD(NOW(), INTERVAL 7 DAY))"
            );
            insertPs.setString(1, username);
            insertPs.setInt(2, bookId);

            int inserted = insertPs.executeUpdate();

            if (inserted > 0) {
                // ✅ Decrease quantity
                PreparedStatement updateQuantity = conn.prepareStatement(
                    "UPDATE books SET quantity = quantity - 1 WHERE id = ?"
                );
                updateQuantity.setInt(1, bookId);
                updateQuantity.executeUpdate();

                // ✅ If quantity becomes 0, update status as borrowed
                PreparedStatement updateStatus = conn.prepareStatement(
                    "UPDATE books SET status = 'borrowed' WHERE id = ? AND quantity = 0"
                );
                updateStatus.setInt(1, bookId);
                updateStatus.executeUpdate();

                out.println("<h2 style='color:lime;'>✅ Book borrowed successfully!</h2>");
            } else {
                out.println("<h2 style='color:red;'>❌ Failed to borrow book. Please try again.</h2>");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2 style='color:red;'>Error: " + e.getMessage() + "</h2>");
        }

        out.println("<br><a href='userdashboard.jsp'><button>Back to Dashboard</button></a>");
        out.println("&nbsp;&nbsp;");
        out.println("<a href='ViewBooks?page=1'><button>Back to View Books</button></a>");

        out.println("</body></html>");
    }
}
