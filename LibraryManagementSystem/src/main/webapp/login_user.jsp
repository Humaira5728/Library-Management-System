<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            height: 100vh;
            background: url('https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRNyJmjHDsSz7ZMRPe5m2dRx5J0eMdM2_b5yg&s') no-repeat center center fixed;
            background-size: cover;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
        }
        form {
            display: inline-block;
            background: rgba(255, 255, 255, 0.9);
            padding: 20px;
            border-radius: 10px;
            box-shadow: 2px 2px 10px #ccc;
        }
        input, button {
            padding: 10px;
            margin: 10px;
            width: 90%;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
        button {
            background: #007bff;
            color: white;
            border: none;
            cursor: pointer;
        }
        button:hover {
            background: #0056b3;
        }
        .register-btn {
            background: #28a745;
            color: white;
            border: none;
            cursor: pointer;
            padding: 10px 15px;
            border-radius: 5px;
        }
        .register-btn:hover {
            background: #218838;
        }
        h2 {
            color: #fff;
            text-shadow: 1px 1px 4px rgba(0,0,0,0.6);
            margin-bottom: 15px;
        }
        p {
            color: white;
            text-shadow: 1px 1px 3px rgba(0,0,0,0.7);
        }
    </style>
</head>
<body>
    <h2>User Login</h2>
    <form action="userLogin" method="post">
        <input type="text" name="username" placeholder="Username" required /><br/>
        <input type="password" name="password" placeholder="Password" required /><br/>
        <button type="submit">Login</button>
    </form>

    <% if (request.getParameter("error") != null) { %>
        <p style="color: red; background: rgba(255,255,255,0.8); padding: 5px; border-radius: 5px; margin-top:10px;">
            Invalid user credentials.
        </p>
    <% } %>

    <!-- Register Button -->
    <div style="margin-top: 20px;">
        <p>If you don't have an account, please register:</p>
        <button class="register-btn" onclick="window.location.href='register.jsp'">Register</button>
    </div>
</body>
</html>
