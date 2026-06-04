<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>

<head>
    <title>Customers</title>
</head>

<body>

<h1>Customer List</h1>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Role</th>
    </tr>

    <c:forEach items="${users}" var="user">

        <tr>

            <td>${user.userId}</td>

            <td>${user.fullName}</td>

            <td>${user.email}</td>

            <td>${user.phone}</td>

            <td>${user.role.roleName}</td>

        </tr>

    </c:forEach>

</table>

<br>

<a href="${pageContext.request.contextPath}/receptionist/dashboard">
    Back
</a>

</body>

</html>