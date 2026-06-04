<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Admin Reports</title>
</head>
<body>

<h1>Admin Reports Dashboard</h1>

<table border="1">

    <tr>
        <th>Report</th>
        <th>Value</th>
    </tr>

    <tr>
        <td>Total Rooms</td>
        <td>${totalRooms}</td>
    </tr>

    <tr>
        <td>Available Rooms</td>
        <td>${availableRooms}</td>
    </tr>

    <tr>
        <td>Booked Rooms</td>
        <td>${bookedRooms}</td>
    </tr>

    <tr>
        <td>Total Customers</td>
        <td>${totalCustomers}</td>
    </tr>

    <tr>
        <td>Total Bookings</td>
        <td>${totalBookings}</td>
    </tr>

    <tr>
        <td>Total Paid Revenue</td>
        <td>${totalPaidRevenue}</td>
    </tr>

</table>

<br><br>

<a href="${pageContext.request.contextPath}/admin/dashboard">
    Back To Dashboard
</a>

</body>
</html>