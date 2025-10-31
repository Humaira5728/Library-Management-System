<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="javax.servlet.http.*, javax.servlet.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <style>
        body {
    font-family: Arial, sans-serif;
    background: url('https://facts.stanford.edu/wp-content/uploads/sites/20/2025/02/Libraries_20220414_Libraries_800x467jpg.jpg') no-repeat center center fixed;
    background-size: cover;
    text-align: center;
    padding-top: 100px;
}

        form {
            display: inline-block;
            background: rgba(255, 255, 255, 0.6); 
    padding: 40px;
    border-radius: 10px;
    backdrop-filter: blur(1px);
        }
        input, button {
            margin: 10px;
            padding: 10px;
        }
    </style>
</head>
<body>

<form action="login" method="post">
    <h2>Login Page</h2>

    <input type="text" name="username" placeholder="Username" required /><br/>
    <input type="password" name="password" placeholder="Password" required /><br/>
    <button type="submit">Login</button>
</form>

<% 
    String errorMessage = (String) request.getAttribute("errorMessage");
    if (errorMessage != null) {
%>
    <p style="color: red;"><%= errorMessage %></p>
<%
    }
%>



</body>
</html>
