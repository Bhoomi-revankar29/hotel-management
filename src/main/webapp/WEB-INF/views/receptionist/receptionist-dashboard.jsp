<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Receptionist Dashboard</title>
</head>
<body>

<h1>Receptionist Dashboard</h1>

<h3>
Welcome :
${sessionScope.loggedInUser.fullName}
</h3>

<hr>

<a href="${pageContext.request.contextPath}/receptionist/customers">
    View Customers
</a>

<br><br>

<a href="${pageContext.request.contextPath}/receptionist/available-rooms">
    Available Rooms
</a>

<br><br>

<a href="${pageContext.request.contextPath}/receptionist/bookings">
    View All Bookings
</a>

<br><br>

<a href="${pageContext.request.contextPath}/receptionist/payments">
    View Payments
</a>

<br><br>

<a href="${pageContext.request.contextPath}/logout">
    Logout
</a>

</body>
</html>