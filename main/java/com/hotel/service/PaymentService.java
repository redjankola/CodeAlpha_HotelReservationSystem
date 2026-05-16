package com.hotel.service;

import com.hotel.model.Payment;
import com.hotel.model.Reservation;

public class PaymentService {

    public boolean processPayment(
            Reservation reservation,
            String method) {

        Payment payment =
                new Payment(
                        reservation
                                .getTotalPrice(),
                        method
                );

        boolean success =
                payment
                        .processPayment();

        if (success) {

            reservation
                    .setPaid(true);
        }

        return success;
    }
}