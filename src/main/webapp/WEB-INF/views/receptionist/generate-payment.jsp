<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Generate Payment</title>
</head>
<body>

<h1>Generate Payment</h1>

<form method="post">

    <input type="hidden"
           name="bookingId"
           value="${bookingId}">

    Payment Method:

    <select name="paymentMethod">
        <option value="CASH">Cash</option>
        <option value="CARD">Card</option>
        <option value="UPI">UPI</option>
    </select>

    <br><br>

    <button type="submit">
        Generate Payment
    </button>

</form>

<br>

<a href="${pageContext.request.contextPath}/receptionist/bookings">
    Back To Bookings
</a>

</body>
</html>