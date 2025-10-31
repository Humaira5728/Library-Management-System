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
    <title>User Dashboard</title>
    <style>
        body { 
            font-family: Arial; 
            margin: 0;
            height: 100vh;
            background: url('https://thumbs.dreamstime.com/b/library-books-background-book-closet-filled-41199253.jpg') no-repeat center center fixed;
            background-size: cover;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
        }
        .container {
            background: rgba(255, 255, 255, 0.9);
            padding: 25px 40px;
            border-radius: 10px;
            box-shadow: 0px 4px 8px rgba(0,0,0,0.2);
            text-align: center;
        }
        h2 {
            margin-bottom: 20px;
            color: #333;
        }
        a { 
            display: block; 
            margin: 10px 0; 
            font-size: 18px; 
            color: #007bff;
            text-decoration: none;
            font-weight: bold;
        }
        a:hover {
            text-decoration: underline;
            color: #0056b3;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Welcome, <%= username %>!</h2>

        <a href="ViewBooks?page=1">View All Books</a>
        <a href="borrowbook.jsp">Borrow Books</a>
        <a href="duedate.jsp">View Borrowed Books</a>
        <a href="userReturnBook">Return Book</a>
        <a href="logout.jsp">Logout</a>
    </div>
</body>
</html>
