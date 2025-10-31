<%@ page import="javax.servlet.http.*, javax.servlet.*" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: url('https://dpcoepune.edu.in/wp-content/uploads/2024/07/DSC00841-1-scaled.jpg') no-repeat center center fixed;
            backdrop-filter: blur(4px);    
            background-size: cover;
            margin: 0;
            padding: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .content-box {
    background: white;
    padding: 40px 60px;
    border-radius: 12px;
    box-shadow: 0 0 15px rgba(0, 0, 0, 0.3);
    text-align: center;

}


        .content-box h2, .content-box a {
            color: black;
            margin: 10px 0;
            font-size: 18px;
            text-decoration: none;
            display: block;
        }

        .content-box a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="content-box">
        <h2>Welcome, <%= username %>!</h2><br>
        <a href="addBook.jsp">Add Book</a>
        <a href="ViewBooks.jsp">View All Books</a>
        <a href="viewBorrowedBooks">View Borrowed Books</a>
        <a href="returnedBooks">Check Return Status</a>
        <a href="deleteBook.jsp">Delete Book</a>
        <a href="logout.jsp">Logout</a>
    </div>
</body>
</html>
