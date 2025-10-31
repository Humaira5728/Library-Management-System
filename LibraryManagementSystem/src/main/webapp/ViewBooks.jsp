<%@ page import="java.util.*, com.library.models.Book" %>
<%
    // Redirect to servlet if opened directly
    if (request.getAttribute("books") == null) {
        response.sendRedirect("ViewBooks?page=1");
        return;
    }

    List<Book> books = (List<Book>) request.getAttribute("books");
    int currentPage = (int) request.getAttribute("currentPage");
    int totalPages = (int) request.getAttribute("totalPages");
    String searchQuery = request.getParameter("search") != null ? request.getParameter("search") : "";

    // Check role
    String role = (String) session.getAttribute("role");
    String dashboardPage = "userdashboard.jsp";
    if ("admin".equalsIgnoreCase(role)) {
        dashboardPage = "admindashboard.jsp";
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>All Books</title>
    <style>
        body {
    font-family: Arial, sans-serif;
    background: url('https://media.istockphoto.com/id/505551939/photo/library.jpg?s=612x612&w=0&k=20&c=lGwjpaVR2__plgaEeRiLZ0n1up16Zm3PW6zlR4paabI=') no-repeat center center fixed;
    background-size: cover;
    margin: 0;
    padding: 0;
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
}

.content-box {
    background: rgba(255, 255, 255, 0.7);
    backdrop-filter: blur(4px);
    padding: 30px 40px;
    border-radius: 12px;
    box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.3);
    width: 90%;
    max-width: 1000px;
}

table, th, td {
    border: 1px solid black;
    border-collapse: collapse;
    padding: 8px;
}

table {
    width: 100%;
    margin-top: 20px;
}

.pagination {
    text-align: center;
    margin-top: 15px;
}

.pagination button {
    padding: 6px 12px;
    margin: 2px;
}

.search-bar {
    margin-bottom: 15px;
}

.btn {
    background: #28a745;
    color: white;
    border: none;
    padding: 5px 10px;
    cursor: pointer;
}

.btn:disabled {
    background: gray;
}

    </style>
</head>
<body>
    <div class="content-box">
        <h2>All Books</h2>

        <!-- Search Bar -->
        <div class="search-bar">
            <form action="ViewBooks" method="get">
                <input type="text" name="search" placeholder="Search by Title or Author" value="<%= searchQuery %>">
                <button type="submit">Search</button>
            </form>
        </div>

        <!-- Table -->
        <table>
            <tr>
                <th>Serial</th>
                <th>Subject ID</th>
                <th>Title</th>
                <th>Author</th>
                <th>Quantity</th>
                <th>Status</th>
                <th>Action</th>
            </tr>

            <% 
                if (books.isEmpty()) { 
            %>
                <tr><td colspan="7" style="text-align:center;">No books found</td></tr>
            <% 
                } else {
                    for (Book book : books) { 
            %>
                <tr>
                    <td><%= book.getSerialNumber() %></td>
                    <td><%= book.getSubjectId() %></td>
                    <td><%= book.getTitle() %></td>
                    <td><%= book.getAuthor() %></td>
                    <td>
                        <% if ("admin".equalsIgnoreCase(role)) { %>
                            <form action="<%=request.getContextPath()%>/updateQuantityServlet" method="post" style="display:inline;">
                                <input type="hidden" name="bookId" value="<%= book.getId() %>">
                                <input type="number" name="quantity" value="<%= book.getQuantity() %>" min="0" style="width:60px;">
                                <button type="submit">Update</button>
                            </form>
                        <% } else { %>
                            <%= book.getQuantity() %>
                        <% } %>
                    </td>
                    <td><%= book.getStatus() %></td>
                    <td>
                        <% if ("admin".equalsIgnoreCase(role)) { %>
                            <form action="<%=request.getContextPath()%>/deleteBook" method="post" style="display:inline;" onsubmit="return confirm('Are you sure you want to delete this book?');">
                                <input type="hidden" name="id" value="<%= book.getId() %>">
                                <button type="submit">Delete</button>
                            </form>
                        <% } else { %>
                            <% if (book.getQuantity() > 0) { %>
                                <form action="<%=request.getContextPath()%>/borrowBookServlet" method="post" style="display:inline;">
                                    <input type="hidden" name="bookId" value="<%= book.getId() %>">
                                    <button type="submit" class="btn">Borrow</button>
                                </form>
                            <% } else { %>
                                <button class="btn" disabled>Not Available</button>
                            <% } %>
                        <% } %>
                    </td>
                </tr>
            <% 
                    }
                }
            %>
        </table>

        <!-- Pagination -->
        <div class="pagination">
            <% if (currentPage > 1) { %>
                <a href="ViewBooks?page=<%= currentPage - 1 %>&search=<%= searchQuery %>"><button>&lt; Prev</button></a>
            <% } %>
            Page <%= currentPage %> of <%= totalPages %>
            <% if (currentPage < totalPages) { %>
                <a href="ViewBooks?page=<%= currentPage + 1 %>&search=<%= searchQuery %>"><button>Next &gt;</button></a>
            <% } %>
        </div>

        <br>
        <a href="<%= dashboardPage %>"><button>Back to Dashboard</button></a>
    </div>
</body>

</html>
