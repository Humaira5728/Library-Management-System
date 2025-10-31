<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Delete Book</title>
    <style>
        body {
            font-family: Arial;
            margin: 0;
            background: url('https://kilaw.edu.kw/wp-content/uploads/2017/07/library2.jpg') no-repeat center center fixed;
            backdrop-filter: blur(4px);    
            background-size: cover;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .container {
             background: rgba(255, 255, 255, 0.3);
            backdrop-filter: blur(4px);       
            padding: 25px;
            border-radius: 10px;
            width: 450px;
            box-shadow: 0px 4px 8px rgba(0,0,0,0.2);
            text-align: center;
        }
        input[type=text] {
            width: 100%;
            padding: 10px;
            margin: 12px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        button {
            background-color: #dc3545;
            color: white;
            padding: 10px 16px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        button:hover {
            background-color: #b02a37;
        }
        .message {
            margin-top: 15px;
            padding: 10px;
            border-radius: 5px;
        }
        .success {
            background-color: #d4edda;
            color: #155724;
        }
        .error {
            background-color: #f8d7da;
            color: #721c24;
        }
        a {
            display: inline-block;
            margin-top: 15px;
            text-decoration: none;
            color: #007bff;
            font-weight: bold;
        }
        a:hover {
            text-decoration: underline;
        }
        h2 {
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Delete Book</h2>
        <form action="deleteBook" method="post">
            <label for="identifier">Enter Serial Number, Title, or Subject ID:</label>
            <input type="text" id="identifier" name="identifier" placeholder="e.g., 1 or Java or JA_5#" required>
            <button type="submit">Delete Book</button>
        </form>

        <!-- Success or Error Messages -->
        <% if (request.getAttribute("message") != null) { %>
            <div class="message success"><%= request.getAttribute("message") %></div>
        <% } else if (request.getAttribute("error") != null) { %>
            <div class="message error"><%= request.getAttribute("error") %></div>
        <% } %>

        <a href="admindashboard.jsp">⬅ Back to Dashboard</a>
    </div>
</body>
</html>
