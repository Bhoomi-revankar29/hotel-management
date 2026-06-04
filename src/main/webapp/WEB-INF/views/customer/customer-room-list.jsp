<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>
<head>
    <title>Available Rooms</title>
</head>
<body>

<h1>Available Rooms</h1>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Room Number</th>
        <th>Type</th>
        <th>Price</th>
        <th>Capacity</th>
        <th>Action</th>
    </tr>

    <c:forEach items="${rooms}" var="room">

        <tr>

            <td>${room.roomId}</td>

            <td>${room.roomNumber}</td>

            <td>${room.roomType}</td>

            <td>${room.pricePerDay}</td>

            <td>${room.capacity}</td>

            <td>

                <a href="#">
                    Book Room
                </a>

            </td>

        </tr>

    </c:forEach>

</table>

<br>

<a href="${pageContext.request.contextPath}/customer/dashboard">
    Back
</a>

</body>
</html>