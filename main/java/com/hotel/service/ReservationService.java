package com.hotel.service;

import com.hotel.model.Reservation;
import com.hotel.model.Room;
import com.hotel.model.RoomCategory;
import com.hotel.storage.FileManager;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ReservationService {

    private final List<Reservation>
            reservations;

    private final HotelService hotelService;

    public ReservationService(
            HotelService hotelService) {

        this.hotelService =
                hotelService;

        reservations =
                FileManager.loadReservations();

        syncBookedRooms();
    }

    private void syncBookedRooms() {

        for (Reservation reservation
                : reservations) {

            for (Room room
                    : hotelService.getRooms()) {

                if (room.getRoomNumber()
                        ==
                        reservation.getRoom()
                                .getRoomNumber()) {

                    room.setAvailable(false);
                }
            }
        }
    }

    public Reservation createReservation(
            String customerName,
            RoomCategory category,
            int days) {

        Room room =
                hotelService
                        .findAvailableRoom(
                                category
                        );

        if (room == null) {
            return null;
        }

        hotelService.bookRoom(room);

        Reservation reservation =
                new Reservation(
                        UUID.randomUUID()
                                .toString()
                                .substring(0, 8),

                        customerName,
                        room,
                        days,
                        false
                );

        reservations.add(reservation);

        FileManager.saveReservations(
                reservations
        );

        return reservation;
    }

    public void cancelReservation(
            Reservation reservation) {

        hotelService.freeRoom(
                reservation.getRoom()
        );

        reservations.remove(
                reservation
        );

        FileManager.saveReservations(
                reservations
        );
    }

    public List<Reservation>
    getReservations() {

        return reservations;
    }

    public void save() {
        FileManager
                .saveReservations(
                        reservations
                );
    }
}