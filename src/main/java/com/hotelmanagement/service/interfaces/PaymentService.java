package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.Payment;

import java.util.List;

public interface PaymentService {

    void generatePayment(Long bookingId, String paymentMethod);

    List<Payment> getAllPayments();

    void acceptPayment(Long paymentId);
}