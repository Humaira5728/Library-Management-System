<%@ page import="java.util.*, com.library.models.BorrowedBook" %>
<%@ page import="javax.servlet.http.*, javax.servlet.*" %>

<%
    List<BorrowedBook> list = (List<BorrowedBook>) request.getAttribute("borrowedBooks");
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Return Borrowed Books</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            margin: 0;
            height: 100vh;
            background: url('https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTg34qitNhYF5MRokQQWdxC4w8KdvPCXiOuiA&s') no-repeat center center fixed;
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
            width: 80%;
        }
        table { 
            margin: auto; 
            border-collapse: collapse; 
            width: 90%; 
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
        .msg { 
            color: green; 
            font-weight: bold; 
            margin-bottom: 15px; 
        }
        .error { 
            color: red; 
            font-weight: bold; 
            margin-bottom: 15px; 
        }
        button {
            margin-top: 15px;
            padding: 8px 15px;
            border: none;
            border-radius: 5px;
            background: red;
            color: #fff;
            cursor: pointer;
        }
        button:hover {
            background: darkred;
        }
        input[type="submit"] {
            background: green;
            color: white;
            border: none;
            padding: 6px 12px;
            border-radius: 5px;
            cursor: pointer;
        }
        input[type="submit"]:hover {
            background: darkgreen;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Books You Have Borrowed</h2>

    <% if (message != null) { %>
        <div class="<%= message.contains("success") ? "msg" : "error" %>">
            <%= message %>
        </div>
    <% } %>

    <table>
        <tr>
            <th>ID</th>
            <th>Student Username</th>
            <th>Book ID</th>
            <th>Issue Date</th>
            <th>Action</th>
        </tr>
        <% if (list != null && !list.isEmpty()) {
            for (BorrowedBook b : list) {
        %>
        <tr>
            <td><%= b.getId() %></td>
            <td><%= b.getUsername() %></td>
            <td><%= b.getBookId() %></td>
            <td><%= b.getIssueDate() %></td>
            <td>
                <!-- This POST will call doPost() -->
                <form method="post" action="userReturnBook">
                    <input type="hidden" name="bookId" value="<%= b.getBookId() %>" />
                    <input type="submit" value="Return" />
                </form>
            </td>
        </tr>
        <% } } else { %>
        <tr><td colspan="5">No borrowed books found.</td></tr>
        <% } %>
    </table>

    <br>
    <a href="userdashboard.jsp"><button type="button">Back to Dashboard</button></a>
</div>

</body>
</html>
