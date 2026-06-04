package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.Booking;

import java.util.List;

public interface BookingRepository {

    void save(Booking booking);

    List<Booking> findAll();

    List<Booking> findByUserId(Long userId);

    Booking findById(Long bookingId);

    void update(Booking booking);
}