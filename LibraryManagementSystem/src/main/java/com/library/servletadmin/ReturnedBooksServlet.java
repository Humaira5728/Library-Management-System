package com.library.servletadmin;

import com.library.dao.BorrowedBookDAO;
import com.library.models.BorrowedBook;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/returnedBooks")
public class ReturnedBooksServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ✅ Check Admin Session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null || 
            !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        BorrowedBookDAO dao = new BorrowedBookDAO();
        List<BorrowedBook> list = dao.getAllBorrowedBooksWithStatus();

        request.setAttribute("borrowedBooks", list);
        request.getRequestDispatcher("return.jsp").forward(request, response);

    }
}


