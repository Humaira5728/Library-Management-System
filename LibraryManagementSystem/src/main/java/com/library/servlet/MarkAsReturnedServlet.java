package com.library.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.library.dao.BorrowedBookDAO;

@WebServlet("/markAsReturned")
public class MarkAsReturnedServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int bookId = Integer.parseInt(request.getParameter("bookId"));
        BorrowedBookDAO dao = new BorrowedBookDAO();

        boolean success = dao.markAsReturned(bookId);
        if (success) {
            response.sendRedirect("viewBorrowedBooks"); 
        } else {
            response.getWriter().println("Error marking book as returned.");
        }
    }
}
