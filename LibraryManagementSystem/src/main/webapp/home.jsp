<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Library Home</title>
    <style>
        body {
    font-family: Arial, sans-serif;
    background: url('https://cdn.prod.website-files.com/604a97c70aee09eed25ce991/61897a35583a9b51db018d3e_MartinPublicSeating-97560-Importance-School-Library-blogbanner1.jpg') no-repeat center center fixed;
    background-size: cover;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

        .container {
    text-align: center;
    background: rgba(255, 255, 255, 0.6); 
    padding: 40px;
    border-radius: 10px;
    backdrop-filter: blur(1px);
}

        h1 {
            margin-bottom: 30px;
        }
        form {
            margin: 10px;
        }
        button {
            padding: 10px 20px;
            font-size: 16px;
            border: none;
            background-color: #4CAF50;
            color: white;
            border-radius: 5px;
            cursor: pointer;
        }
        button:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Welcome to the Codegnan Book Studio</h1>
        <form action="navigate" method="post">
            <input type="hidden" name="role" value="admin">
            <button type="submit">Admin</button>
        </form>

        <form action="navigate" method="post">
            <input type="hidden" name="role" value="user">
            <button type="submit">User</button>
        </form>
    </div>
</body>
</html>
