<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Add Room</title>
</head>
<body>

<h1>Add Room</h1>

<form method="post">

    Room Number:
    <input type="text"
           name="roomNumber">
    <br><br>

    Room Type:
    <select name="roomType">

        <option value="STANDARD">
            Standard
        </option>

        <option value="DELUXE">
            Deluxe
        </option>

        <option value="SUITE">
            Suite
        </option>

    </select>

    <br><br>

    Price Per Day:
    <input type="number"
           step="0.01"
           name="price">

    <br><br>

    Capacity:
    <input type="number"
           name="capacity">

    <br><br>

    Status:
    <select name="status">

        <option value="AVAILABLE">
            Available
        </option>

        <option value="MAINTENANCE">
            Maintenance
        </option>

        <option value="BOOKED">
            Booked
        </option>

    </select>

    <br><br>

    <button type="submit">
        Save Room
    </button>

</form>

</body>
</html>