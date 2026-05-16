package com.hotel.service;

import com.hotel.model.Room;
import com.hotel.model.RoomCategory;

import java.util.ArrayList;
import java.util.List;

public class HotelService {

    private final List<Room> rooms =
            new ArrayList<>();

    public HotelService() {
        initializeRooms();
    }

    private void initializeRooms() {

        for (int i = 101; i <= 110; i++) {
            rooms.add(new Room(
                    i,
                    RoomCategory.STANDARD,
                    true
            ));
        }

        for (int i = 201; i <= 210; i++) {
            rooms.add(new Room(
                    i,
                    RoomCategory.DELUXE,
                    true
            ));
        }

        for (int i = 301; i <= 305; i++) {
            rooms.add(new Room(
                    i,
                    RoomCategory.SUITE,
                    true
            ));
        }
    }

    public Room findAvailableRoom(
            RoomCategory category) {

        for (Room room : rooms) {

            if (room.getCategory() == category
                    && room.isAvailable()) {

                return room;
            }
        }

        return null;
    }

    public void bookRoom(Room room) {
        room.setAvailable(false);
    }

    public void freeRoom(Room room) {
        room.setAvailable(true);
    }

    public List<Room> getRooms() {
        return rooms;
    }
}