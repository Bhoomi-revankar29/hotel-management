<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Customer Dashboard</title>
</head>
<body>

<h1>Customer Dashboard</h1>

<h3>
Welcome :
${sessionScope.loggedInUser.fullName}
</h3>

<hr>

<a href="${pageContext.request.contextPath}/customer/rooms">
    View Available Rooms
</a>

<br><br>

<a href="${pageContext.request.contextPath}/customer/my-bookings">
    My Bookings
</a>

<br><br>

<a href="${pageContext.request.contextPath}/logout">
    Logout
</a>

</body>
</html>