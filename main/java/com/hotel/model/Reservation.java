package com.hotel.model;

public class Reservation {

    private String reservationId;
    private String customerName;
    private Room room;
    private int days;
    private boolean paid;

    public Reservation(String reservationId,
                       String customerName,
                       Room room,
                       int days,
                       boolean paid) {

        this.reservationId = reservationId;
        this.customerName = customerName;
        this.room = room;
        this.days = days;
        this.paid = paid;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Room getRoom() {
        return room;
    }

    public int getDays() {
        return days;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public double getTotalPrice() {
        return room.getPrice() * days;
    }
}