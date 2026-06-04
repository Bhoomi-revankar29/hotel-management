<%@ page contentType="text/html;charset=UTF-8" %>

<html>

<head>
    <title>Register</title>
</head>

<body>

<h2>Customer Registration</h2>

<form action="register"
      method="post">

    Full Name:
    <input type="text"
           name="fullName">

    <br><br>

    Email:
    <input type="email"
           name="email">

    <br><br>

    Password:
    <input type="password"
           name="password">

    <br><br>

    Phone:
    <input type="text"
           name="phone">

    <br><br>

    <button type="submit">
        Register
    </button>

</form>

</body>

</html>