package com.hotel.model;

public class Payment {

    private double amount;
    private String method;
    private boolean successful;

    public Payment(double amount, String method) {
        this.amount = amount;
        this.method = method;
        this.successful = false;
    }

    public boolean processPayment() {
        successful = true;
        return successful;
    }

    public double getAmount() {
        return amount;
    }

    public String getMethod() {
        return method;
    }

    public boolean isSuccessful() {
        return successful;
    }
}