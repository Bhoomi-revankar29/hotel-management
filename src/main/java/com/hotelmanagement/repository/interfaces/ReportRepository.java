package com.hotelmanagement.repository.interfaces;

import java.math.BigDecimal;

public interface ReportRepository {

    Long getTotalRooms();

    Long getAvailableRooms();

    Long getBookedRooms();

    Long getTotalCustomers();

    Long getTotalBookings();

    BigDecimal getTotalPaidRevenue();
}