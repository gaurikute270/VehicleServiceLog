<%@ page language="java" %>
<html>
<head>
<title>Vehicle Service Log</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f5f7fa;
        margin: 0;
        padding: 0;
    }

    h1 {
        background-color: #2c3e50;
        color: white;
        padding: 20px;
        text-align: center;
        margin: 0;
    }

    .container {
        text-align: center;
        margin-top: 60px;
    }

    a {
        display: inline-block;
        margin: 15px;
        padding: 10px 20px;
        background-color: #3498db;
        color: white;
        text-decoration: none;
        border-radius: 6px;
        font-size: 16px;
        transition: background-color 0.3s ease;
    }

    a:hover {
        background-color: #2980b9;
    }

    footer {
        text-align: center;
        padding: 10px;
        background-color: #2c3e50;
        color: white;
        position: fixed;
        bottom: 0;
        width: 100%;
        font-size: 14px;
    }
</style>
</head>
<body>
    <h1>Vehicle Service Log</h1>

    <div class="container">
        <a href="addService.jsp"> Add Service</a>
        <a href="listService">View All Services</a>
    </div>

    <footer>
        Vehicle Service Log System — Powered by JSP & Servlets
    </footer>
</body>
</html>
