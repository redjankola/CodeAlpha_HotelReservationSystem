package com.hotel.model;

public enum RoomCategory {

    STANDARD(80),
    DELUXE(150),
    SUITE(300);

    private final double price;

    RoomCategory(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}