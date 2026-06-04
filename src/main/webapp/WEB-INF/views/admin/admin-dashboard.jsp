<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Admin Dashboard</title>
</head>
<body>

<h1>Admin Dashboard</h1>

<h3>
Welcome :
${sessionScope.loggedInUser.fullName}
</h3>

<hr>

<a href="${pageContext.request.contextPath}/admin/room/add">
    Add Room
</a>

<br><br>

<a href="${pageContext.request.contextPath}/admin/rooms">
    View Rooms
</a>

<br><br>

<a href="${pageContext.request.contextPath}/admin/reports">
    View Reports
</a>

<br><br>

<a href="${pageContext.request.contextPath}/logout">
    Logout
</a>

</body>
</html>