package com.hotelmanagement.service.interfaces;

import java.math.BigDecimal;

public interface ReportService {

    Long getTotalRooms();

    Long getAvailableRooms();

    Long getBookedRooms();

    Long getTotalCustomers();

    Long getTotalBookings();

    BigDecimal getTotalPaidRevenue();
}