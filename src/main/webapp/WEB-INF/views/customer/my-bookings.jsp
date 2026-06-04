<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>
<head>
    <title>My Bookings</title>
</head>
<body>

<h1>My Bookings</h1>

<table border="1">

    <tr>
        <th>Booking ID</th>
        <th>Room Number</th>
        <th>Room Type</th>
        <th>Check-In</th>
        <th>Check-Out</th>
        <th>Total Amount</th>
        <th>Status</th>
    </tr>

    <c:forEach items="${bookings}" var="booking">

        <tr>
            <td>${booking.bookingId}</td>
            <td>${booking.room.roomNumber}</td>
            <td>${booking.room.roomType}</td>
            <td>${booking.checkInDate}</td>
            <td>${booking.checkOutDate}</td>
            <td>${booking.totalAmount}</td>
            <td>${booking.bookingStatus}</td>
        </tr>

    </c:forEach>

</table>

<br><br>

<a href="${pageContext.request.contextPath}/customer/dashboard">
    Back To Dashboard
</a>

</body>
</html>