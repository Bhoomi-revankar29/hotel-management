package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.Booking;

import java.util.List;

public interface BookingService {

    void createBooking(Booking booking);

    List<Booking> getAllBookings();

    List<Booking> getBookingsByUserId(Long userId);

    void checkIn(Long bookingId);

    void checkOut(Long bookingId);
}