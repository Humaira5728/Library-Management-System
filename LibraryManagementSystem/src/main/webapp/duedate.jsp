<%@ page import="java.util.*, java.sql.*" %>
<%@ page import="javax.servlet.http.*, javax.servlet.*" %>

<%
    // Use implicit session
    String username = (String) session.getAttribute("username");

    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Map<String, String>> borrowedBooks = new ArrayList<>();
    Connection conn = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_db", "root", "humaira@1");

        PreparedStatement ps = conn.prepareStatement(
            "SELECT b.title, b.author, bb.due_date " +
            "FROM borrowed_books bb " +
            "JOIN books b ON bb.book_id = b.id " +
            "WHERE bb.student_username = ? AND bb.returnDate IS NULL"
        );
        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Map<String, String> bookData = new HashMap<>();
            bookData.put("title", rs.getString("title"));
            bookData.put("author", rs.getString("author"));
            bookData.put("due_date", rs.getString("due_date"));
            borrowedBooks.add(bookData);
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        if (conn != null) conn.close();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Borrowed Books</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            margin: 0;
            height: 100vh;
            background: url('https://media.gettyimages.com/id/1193288605/photo/computer-and-bookshelves-in-modern-library.jpg?s=612x612&w=gi&k=20&c=9Pbsoqyn7VhMiDKse506QBi7YuclSnj2FNEUA87_jq4=') no-repeat center center fixed;
            background-size: cover;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
        }
        .container {
            background: rgba(255, 255, 255, 0.9);
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0px 4px 8px rgba(0,0,0,0.2);
            text-align: center;
            width:800px;
        }
        table { 
            margin: auto; 
            border-collapse: collapse; 
            width: 100%; 
        }
        th, td { 
            padding: 10px; 
            border: 1px solid black; 
            background: #fff;
        }
        th { 
            background: #0073e6; 
            color: white; 
        }
        button { 
            margin-top: 20px; 
            padding: 10px 20px; 
            background: green; 
            color: white; 
            border: none; 
            cursor: pointer; 
            border-radius: 5px;
        }
        button:hover {
            background: darkgreen;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Borrowed Books by <%= username %>:</h2>

    <table>
        <tr>
            <th>Title</th>
            <th>Author</th>
            <th>Due Date</th>
        </tr>
        <%
            if (!borrowedBooks.isEmpty()) {
                for (Map<String, String> book : borrowedBooks) {
        %>
        <tr>
            <td><%= book.get("title") %></td>
            <td><%= book.get("author") %></td>
            <td><%= book.get("due_date") %></td>
        </tr>
        <% } } else { %>
        <tr><td colspan="3">No borrowed books found.</td></tr>
        <% } %>
    </table>

    <p><strong>Total Books Borrowed:</strong> <%= borrowedBooks.size() %></p>

    <!-- Buttons -->
    <a href="userReturnBook"><button type="button">Return Books</button></a>
    <a href="userdashboard.jsp"><button type="button" style="background:red;">Back to Dashboard</button></a>
</div>

</body>
</html>
