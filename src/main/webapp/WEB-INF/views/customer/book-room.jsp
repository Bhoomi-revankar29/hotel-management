<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Book Room</title>
</head>
<body>

<h2>Book Room</h2>

<p style="color:red;">
    ${error}
</p>

<h3>Room Details</h3>

<p>
    Room Number:
    ${room.roomNumber}
</p>

<p>
    Room Type:
    ${room.roomType}
</p>

<p>
    Price Per Day:
    ${room.pricePerDay}
</p>

<form method="post">

    <input type="hidden"
           name="roomId"
           value="${room.roomId}">

    Check-In Date:
    <input type="date"
           name="checkInDate"
           required>

    <br><br>

    Check-Out Date:
    <input type="date"
           name="checkOutDate"
           required>

    <br><br>

    <button type="submit">
        Confirm Booking
    </button>

</form>

<br>

<a href="${pageContext.request.contextPath}/customer/rooms">
    Back To Rooms
</a>

</body>
</html>