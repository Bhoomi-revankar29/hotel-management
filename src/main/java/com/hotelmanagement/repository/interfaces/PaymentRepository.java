package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.Payment;

import java.util.List;

public interface PaymentRepository {

    void save(Payment payment);

    List<Payment> findAll();

    Payment findById(Long paymentId);

    void update(Payment payment);
}