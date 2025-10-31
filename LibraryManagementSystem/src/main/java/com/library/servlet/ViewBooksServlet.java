package com.library.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.library.models.Book;

@WebServlet("/ViewBooks")
public class ViewBooksServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int page = 1;
        int recordsPerPage = 10;

        // Get page number
        String pageParam = request.getParameter("page");
        if (pageParam != null) {
            page = Integer.parseInt(pageParam);
        }

        // Search keyword
        String search = request.getParameter("search");
        if (search == null) search = "";

        List<Book> books = new ArrayList<>();
        int totalRecords = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", "root", "humaira@1");

            // Count total records matching search
            String countQuery = "SELECT COUNT(*) FROM books WHERE title LIKE ? OR author LIKE ?";
            PreparedStatement countPs = conn.prepareStatement(countQuery);
            countPs.setString(1, "%" + search + "%");
            countPs.setString(2, "%" + search + "%");
            ResultSet countRs = countPs.executeQuery();
            if (countRs.next()) {
                totalRecords = countRs.getInt(1);
            }

            // Fetch books for current page
            String selectQuery = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ? LIMIT ?, ?";
            PreparedStatement ps = conn.prepareStatement(selectQuery);
            ps.setString(1, "%" + search + "%");
            ps.setString(2, "%" + search + "%");
            ps.setInt(3, (page - 1) * recordsPerPage);
            ps.setInt(4, recordsPerPage);

            ResultSet rs = ps.executeQuery();

            int serial = 1 + (page - 1) * recordsPerPage;

            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id")); // actual DB ID
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setQuantity(rs.getInt("quantity"));
                book.setStatus(rs.getString("status"));

                // Generate Subject ID
                String title = rs.getString("title");
                String prefix = title.length() >= 2 ? title.substring(0, 2).toUpperCase() : title.toUpperCase();
                String subjectId = prefix + "_" + rs.getInt("id") + "#"; // Based on DB id
                book.setSubjectId(subjectId);


                book.setSerialNumber(serial); // Requires field in Book.java
                books.add(book);
                serial++;
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        int totalPages = (int) Math.ceil(totalRecords * 1.0 / recordsPerPage);

        // Set data for JSP
        request.setAttribute("books", books);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("currentPage", page);
        request.setAttribute("search", search);

        RequestDispatcher rd = request.getRequestDispatcher("ViewBooks.jsp");
        rd.forward(request, response);
    }
}
