<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Dashboard</title>
</head>
<body>

<h1>Welcome to Hotel Management System</h1>

<h3>
Logged In User :
${sessionScope.loggedInUser.fullName}
</h3>

<h3>
Role :
${sessionScope.role}
</h3>

<a href="${pageContext.request.contextPath}/logout">
    Logout
</a>

</body>
</html>