package com.library.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.library.dao.BookDAO;
import com.library.models.Book;

@WebServlet("/searchBook")
public class SearchBookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String query = request.getParameter("query");
            String role = request.getParameter("role"); // Get role
            BookDAO bookDAO = new BookDAO();
            List<Book> result = bookDAO.searchBooks(query);

            request.setAttribute("searchResult", result);
            request.setAttribute("userRole", role); // Forward role
            request.getRequestDispatcher("searchResults.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}

