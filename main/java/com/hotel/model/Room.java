package com.hotel.model;

public class Room {

    private int roomNumber;
    private RoomCategory category;
    private boolean available;

    public Room(int roomNumber,
                RoomCategory category,
                boolean available) {

        this.roomNumber = roomNumber;
        this.category = category;
        this.available = available;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public RoomCategory getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getPrice() {
        return category.getPrice();
    }

    @Override
    public String toString() {
        return roomNumber + " - " + category;
    }
}