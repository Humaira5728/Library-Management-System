<%@ page import="java.util.*, com.library.models.BorrowedBook" %>
<%
    List<BorrowedBook> borrowedBooks = (List<BorrowedBook>) request.getAttribute("borrowedBooks");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Borrowed Books Summary</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: url('https://d4804za1f1gw.cloudfront.net/wp-content/uploads/sites/50/2018/11/hero.jpg') no-repeat center center fixed;
            background-size: cover;
            padding: 30px;
            text-align: center;
        }
        .container {
            background: rgba(255, 255, 255, 0.4); 
            width: 90%;
            max-width: 1000px;
            margin: auto;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0px 4px 8px rgba(0,0,0,0.2);
            backdrop-filter: blur(2px);
        }
        h2 {
            color: #007BFF;
        }
        table {
            margin: auto;
            border-collapse: collapse;
            width: 100%;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 10px 15px;
        }
        th {
            background-color: #007BFF;
            color: white;
        }
        tr:nth-child(even) {
            background-color: #f0f8ff;
        }
        .btn {
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #28a745;
            color: white;
            border: none;
            text-decoration: none;
            font-weight: bold;
            border-radius: 5px;
            display: inline-block;
        }
        .btn:hover {
            background-color: #218838;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Borrowed Books Summary</h2>

        <% if (borrowedBooks != null && !borrowedBooks.isEmpty()) { %>
            <p>Total Books Borrowed by Students: <strong><%= borrowedBooks.size() %></strong></p>
            <table>
                <tr>
                    <th>Borrow ID</th>
                    <th>Book ID</th>
                    <th>Book Title</th>
                    <th>Borrowed By (Username)</th>
                    <th>Borrow Date</th>
                    <th>Due Date</th>
                </tr>
                <% for (BorrowedBook book : borrowedBooks) { %>
                    <tr>
                        <td><%= book.getBorrowId() %></td>
                        <td><%= book.getBookId() %></td>
                        <td><%= book.getBookTitle() %></td>
                        <td><%= book.getUsername() %></td>
                        <td><%= book.getIssueDate() %></td>
                        <td><%= book.getDueDate() %></td>
                    </tr>
                <% } %>
            </table>
        <% } else { %>
            <p>No books have been borrowed yet.</p>
        <% } %>

        <br>
        <a href="admindashboard.jsp" class="btn">Back to Dashboard</a>
        <a href="ViewBooks.jsp" class="btn" style="margin-left: 10px;">Back to Search Book</a>
    </div>
</body>
</html>
