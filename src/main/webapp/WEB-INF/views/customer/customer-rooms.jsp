<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>
<head>
    <title>Available Rooms</title>
</head>
<body>

<h2>Available Rooms</h2>

<table border="1">

    <tr>
        <th>Room Number</th>
        <th>Room Type</th>
        <th>Price Per Day</th>
        <th>Capacity</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

    <c:forEach items="${rooms}" var="room">

        <tr>
            <td>${room.roomNumber}</td>
            <td>${room.roomType}</td>
            <td>${room.pricePerDay}</td>
            <td>${room.capacity}</td>
            <td>${room.status}</td>

            <td>
                <c:if test="${room.status eq 'AVAILABLE'}">
                    <a href="${pageContext.request.contextPath}/customer/book-room?roomId=${room.roomId}">
                        Book Now
                    </a>
                </c:if>

                <c:if test="${room.status ne 'AVAILABLE'}">
                    Not Available
                </c:if>
            </td>
        </tr>

    </c:forEach>

</table>

<br><br>

<a href="${pageContext.request.contextPath}/customer/dashboard">
    Back To Dashboard
</a>

</body>
</html>