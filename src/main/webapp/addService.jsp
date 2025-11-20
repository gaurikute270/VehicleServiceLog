<%@ page language="java" %>
<html>
<head>
<title>Add Vehicle Service</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f6f9;
        margin: 0;
        padding: 0;
    }

    h2 {
        background-color: #2c3e50;
        color: white;
        padding: 15px;
        text-align: center;
        margin: 0;
    }

    form {
        background-color: white;
        max-width: 450px;
        margin: 40px auto;
        padding: 25px;
        border-radius: 10px;
        box-shadow: 0 4px 8px rgba(0,0,0,0.1);
    }

    label {
        font-weight: bold;
        display: block;
        margin-top: 12px;
    }

    input[type="date"],
    input[type="number"],
    textarea {
        width: 100%;
        padding: 10px;
        margin-top: 5px;
        border: 1px solid #ccc;
        border-radius: 6px;
        box-sizing: border-box;
    }

    textarea {
        resize: vertical;
        height: 80px;
    }

    input[type="submit"] {
        background-color: #3498db;
        color: white;
        border: none;
        padding: 12px 18px;
        border-radius: 6px;
        cursor: pointer;
        margin-top: 15px;
        width: 100%;
        font-size: 16px;
        transition: background-color 0.3s ease;
    }

    input[type="submit"]:hover {
        background-color: #2980b9;
    }

    a {
        display: block;
        text-align: center;
        margin-top: 20px;
        text-decoration: none;
        color: #2c3e50;
        font-weight: bold;
    }

    a:hover {
        color: #2980b9;
    }
</style>
</head>
<body>

<h2>Add Vehicle Service</h2>

<form action="addService" method="post">
    <label>Date:</label>
    <input type="date" name="date" required>

    <label>Mileage:</label>
    <input type="number" name="mileage" required>

    <label>Cost:</label>
    <input type="number" step="0.01" name="cost" required>

    <label>Notes:</label>
    <textarea name="notes"></textarea>

    <input type="submit" value="Add Service">
</form>

<a href="listService">View All Services</a>

</body>
</html>
