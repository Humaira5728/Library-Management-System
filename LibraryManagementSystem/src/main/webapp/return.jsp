<%@ page import="java.util.*, com.library.models.BorrowedBook" %>
<%
    List<BorrowedBook> list = (List<BorrowedBook>) request.getAttribute("borrowedBooks");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Returned Books</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: url('https://dlifeinteriors.com/wp-content/uploads/2020/09/home-library-1024x665.jpg') no-repeat center center fixed;
            backdrop-filter: blur(4px);    
            background-size: cover;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }
        .container {
            background: rgba(255, 255, 255, 0.95);
            padding: 20px 30px;
            border-radius: 10px;
            box-shadow: 0px 4px 8px rgba(0,0,0,0.3);
            text-align: center;
            width: 90%;
            max-width: 1000px;
        }
        table {
            border-collapse: collapse;
            width: 100%;
        }
        th, td { 
            border: 1px solid black; 
            padding: 8px; 
        }
        table th:first-child,
        table td:first-child {
            width: 60px; 
            text-align: center;
        }
        h2 { 
            color: darkgreen; 
            margin-bottom: 20px;
        }
        button {
            background: darkgreen;
            color: white;
            border: none;
            padding: 8px 15px;
            border-radius: 5px;
            cursor: pointer;
        }
        button:hover {
            background: seagreen;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Returned Books Status</h2>
        <table>
            <tr>
                <th>ID</th>
                <th>Username</th>
                <th>Book Title</th>
                <th>Issue Date</th>
                <th>Return Date</th>
                <th>Status</th>
            </tr>
            <%
                if (list != null && !list.isEmpty()) {
                    for (BorrowedBook b : list) {
            %>
            <tr>
                <td><%= b.getId() %></td>
                <td><%= b.getUsername() %></td>
                <td><%= b.getBookTitle() %></td>
                <td><%= b.getIssueDate() %></td>
                <td><%= b.getReturnDate() != null ? b.getReturnDate() : "Not Returned" %></td>
                <td><%= b.getReturnDate() != null ? "Returned" : "Pending" %></td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr><td colspan="6">No records found.</td></tr>
            <%
                }
            %>
        </table>
        <br><br>
        <a href="admindashboard.jsp"><button>Back to Dashboard</button></a>
    </div>
</body>
</html>
