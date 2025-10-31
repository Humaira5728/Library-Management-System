package com.library.servletadmin;

import com.library.dao.BorrowedBookDAO;
import com.library.models.BorrowedBook;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/viewBorrowedBooks")
public class ViewBorrowedBooksServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ✅ Admin session check (Recommended)
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        // ✅ Fetch borrowed books
        BorrowedBookDAO dao = new BorrowedBookDAO();
        List<BorrowedBook> list = dao.getAllBorrowedBooks();

        request.setAttribute("borrowedBooks", list);
        request.getRequestDispatcher("borrowedbooks.jsp").forward(request, response);
    }
}
