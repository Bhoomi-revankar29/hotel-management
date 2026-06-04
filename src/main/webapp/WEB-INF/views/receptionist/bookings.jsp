<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>
<head>
    <title>All Bookings</title>
</head>
<body>

<h1>All Bookings</h1>

<table border="1">

    <tr>
        <th>Booking ID</th>
        <th>Customer</th>
        <th>Email</th>
        <th>Room Number</th>
        <th>Room Type</th>
        <th>Check-In</th>
        <th>Check-Out</th>
        <th>Total Amount</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

    <c:forEach items="${bookings}" var="booking">

        <tr>
            <td>${booking.bookingId}</td>
            <td>${booking.user.fullName}</td>
            <td>${booking.user.email}</td>
            <td>${booking.room.roomNumber}</td>
            <td>${booking.room.roomType}</td>
            <td>${booking.checkInDate}</td>
            <td>${booking.checkOutDate}</td>
            <td>${booking.totalAmount}</td>
            <td>${booking.bookingStatus}</td>

            <td>
                <c:if test="${booking.bookingStatus eq 'CONFIRMED'}">
                    <a href="${pageContext.request.contextPath}/receptionist/booking/checkin?id=${booking.bookingId}">
                        Check In
                    </a>
                </c:if>

                <c:if test="${booking.bookingStatus eq 'CHECKED_IN'}">
                    <a href="${pageContext.request.contextPath}/receptionist/booking/checkout?id=${booking.bookingId}">
                        Check Out
                    </a>
                </c:if>

                <c:if test="${booking.bookingStatus eq 'CHECKED_OUT'}">
                    <a href="${pageContext.request.contextPath}/receptionist/payment/generate?bookingId=${booking.bookingId}">
                        Generate Payment
                    </a>
                </c:if>
            </td>
        </tr>

    </c:forEach>

</table>

<br><br>

<a href="${pageContext.request.contextPath}/receptionist/dashboard">
    Back To Dashboard
</a>

</body>
</html>