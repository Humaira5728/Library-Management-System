<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            margin: 0;
            height: 100vh;
            background: url('https://img.freepik.com/premium-vector/public-library-interior-stack-book-bookshelf-flat_7081-839.jpg') no-repeat center center fixed;
            background-size: cover;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        form {
            display: inline-block;
            background: rgba(255, 255, 255, 0.9);
            padding: 20px 30px;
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
        a {
            display: inline-block;
            margin-top: 10px;
            color: #007bff;
            text-decoration: none;
        }
        a:hover {
            text-decoration: underline;
        }
        h2 {
            margin-bottom: 15px;
            color: #333;
        }
    </style>
</head>
<body>
    <div>
        <form action="register" method="post">
            <h2>User Registration</h2>
            <input type="text" name="username" placeholder="Username" required /><br/>
            <input type="password" name="password" placeholder="Password" required /><br/>
            <button type="submit">Register</button><br><br>
            <a href="login_user.jsp">Already registered? Go to login</a>
        </form>

        <% if (request.getParameter("error") != null) { %>
            <p style="color: red; background: rgba(255,255,255,0.8); padding: 5px; border-radius: 5px;">
                Username already exists.
            </p>
        <% } %>
    </div>
</body>
</html>
