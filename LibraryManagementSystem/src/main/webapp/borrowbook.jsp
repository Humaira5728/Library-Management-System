<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="javax.servlet.http.*, javax.servlet.*" %>

<%
    // ✅ Check if user is logged in
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Borrow a Book</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            margin: 0;
            height: 100vh;
            background: url('https://t4.ftcdn.net/jpg/06/23/23/83/360_F_623238309_BLHuKgdxJY14bj3Xb19XcUnKY5QqXdb4.jpg') no-repeat center center fixed;
            background-size: cover;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
        }
        .form-box { 
            background: rgba(255, 255, 255, 0.9);
            border: 1px solid #ccc; 
            padding: 30px; 
            display: inline-block; 
            border-radius: 8px; 
            text-align: center;
            box-shadow: 0px 4px 8px rgba(0,0,0,0.2);
        }
        input[type="text"] { 
            width: 250px; 
            padding: 8px; 
            border-radius: 5px; 
            border: 1px solid #ccc;
        }
        .btn { 
            background: green; 
            color: white; 
            border: none; 
            padding: 8px 15px; 
            cursor: pointer;
            border-radius: 5px;
        }
        .btn:hover { background: darkgreen; }
        .back-btn { 
            margin-top: 20px; 
            display: inline-block; 
        }
        h2 {
            margin-bottom: 20px;
            color: bold black;
            text-shadow: 1px 1px 4px rgba(0,0,0,0.6);
        }
    </style>
</head>
<body>

<h2>Borrow a Book</h2>

<div class="form-box">
    <form action="borrowBookServlet" method="post">
        <label for="bookId">Enter Book ID or Title:</label><br><br>
        <input type="text" name="bookId" placeholder="Enter Book ID or Title" required />
        <br><br>
        <input type="submit" value="Borrow" class="btn" />
    </form>
</div>

<br>
<a href="userdashboard.jsp" class="back-btn"><button>Back to Dashboard</button></a>

</body>
</html>
