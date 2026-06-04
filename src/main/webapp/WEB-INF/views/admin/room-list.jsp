<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Room List</title>
</head>
<body>

<h1>All Rooms</h1>

<a href="${pageContext.request.contextPath}/admin/room/add">
    Add New Room
</a>

<br><br>

<table border="1">

<tr>
    <th>ID</th>
    <th>Room Number</th>
    <th>Room Type</th>
    <th>Price</th>
    <th>Capacity</th>
    <th>Status</th>
    <th>Actions</th>
</tr>

<c:forEach items="${rooms}" var="room">

<tr>

    <td>${room.roomId}</td>
    <td>${room.roomNumber}</td>
    <td>${room.roomType}</td>
    <td>${room.pricePerDay}</td>
    <td>${room.capacity}</td>
    <td>${room.status}</td>

    <td>

        <a href="${pageContext.request.contextPath}/admin/room/edit?id=${room.roomId}">
            Edit
        </a>

        |

        <a href="${pageContext.request.contextPath}/admin/room/delete?id=${room.roomId}"
           onclick="return confirm('Delete this room?');">
            Delete
        </a>

    </td>

</tr>

</c:forEach>

</table>

<br><br>

<a href="${pageContext.request.contextPath}/admin/dashboard">
    Back To Dashboard
</a>

</body>
</html>