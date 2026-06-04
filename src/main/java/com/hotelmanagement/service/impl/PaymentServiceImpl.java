package com.hotelmanagement.service.impl;

import com.hotelmanagement.model.Booking;
import com.hotelmanagement.model.Payment;
import com.hotelmanagement.repository.impl.BookingRepositoryImpl;
import com.hotelmanagement.repository.impl.PaymentRepositoryImpl;
import com.hotelmanagement.repository.interfaces.BookingRepository;
import com.hotelmanagement.repository.interfaces.PaymentRepository;
import com.hotelmanagement.service.interfaces.PaymentService;

import java.util.List;

public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository =
            new PaymentRepositoryImpl();

    private final BookingRepository bookingRepository =
            new BookingRepositoryImpl();

    @Override
    public void generatePayment(Long bookingId, String paymentMethod) {

        Booking booking =
                bookingRepository.findById(bookingId);

        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }

        Payment payment = new Payment();

        payment.setBooking(booking);
        payment.setAmount(booking.getTotalAmount());
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentStatus("PENDING");

        paymentRepository.save(payment);
    }

    @Override
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    @Override
    public void acceptPayment(Long paymentId) {

        Payment payment =
                paymentRepository.findById(paymentId);

        if (payment == null) {
            throw new RuntimeException("Payment not found");
        }

        payment.setPaymentStatus("PAID");

        paymentRepository.update(payment);
    }
}