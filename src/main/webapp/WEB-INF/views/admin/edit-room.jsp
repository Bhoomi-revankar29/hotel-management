<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Edit Room</title>
</head>
<body>

<h1>Edit Room</h1>

<form method="post">

    <input type="hidden"
           name="roomId"
           value="${room.roomId}">

    <br>

    Room Number:

    <input type="text"
           name="roomNumber"
           value="${room.roomNumber}">

    <br><br>

    Room Type:

    <input type="text"
           name="roomType"
           value="${room.roomType}">

    <br><br>

    Price:

    <input type="number"
           step="0.01"
           name="price"
           value="${room.pricePerDay}">

    <br><br>

    Capacity:

    <input type="number"
           name="capacity"
           value="${room.capacity}">

    <br><br>

    Status:

    <input type="text"
           name="status"
           value="${room.status}">

    <br><br>

    <button type="submit">
        Update Room
    </button>

</form>

<br><br>

<a href="${pageContext.request.contextPath}/admin/rooms">
    Back To Room List
</a>

</body>
</html>