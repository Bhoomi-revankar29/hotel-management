<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>
<head>
    <title>Payments</title>
</head>
<body>

<h1>Payments</h1>

<table border="1">

    <tr>
        <th>Payment ID</th>
        <th>Booking ID</th>
        <th>Customer</th>
        <th>Room Number</th>
        <th>Amount</th>
        <th>Method</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

    <c:forEach items="${payments}" var="payment">

        <tr>
            <td>${payment.paymentId}</td>
            <td>${payment.booking.bookingId}</td>
            <td>${payment.booking.user.fullName}</td>
            <td>${payment.booking.room.roomNumber}</td>
            <td>${payment.amount}</td>
            <td>${payment.paymentMethod}</td>
            <td>${payment.paymentStatus}</td>

            <td>
                <c:if test="${payment.paymentStatus eq 'PENDING'}">
                    <a href="${pageContext.request.contextPath}/receptionist/payment/accept?id=${payment.paymentId}">
                        Accept Payment
                    </a>
                </c:if>

                <c:if test="${payment.paymentStatus eq 'PAID'}">
                    Paid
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