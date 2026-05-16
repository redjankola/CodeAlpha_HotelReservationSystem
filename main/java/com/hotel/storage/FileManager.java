package com.hotel.storage;

import com.hotel.model.Reservation;
import com.hotel.model.Room;
import com.hotel.model.RoomCategory;
import com.hotel.util.Constants;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    public static void saveReservations(List<Reservation> reservations) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(Constants.FILE_PATH))) {

            for (Reservation reservation : reservations) {

                writer.write(
                        reservation.getReservationId() + "," +
                                reservation.getCustomerName() + "," +
                                reservation.getRoom().getRoomNumber() + "," +
                                reservation.getRoom().getCategory() + "," +
                                reservation.getDays() + "," +
                                reservation.isPaid()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Reservation> loadReservations() {

        List<Reservation> reservations =
                new ArrayList<>();

        File file = new File(Constants.FILE_PATH);

        if (!file.exists()) {
            return reservations;
        }

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String id = data[0];
                String customer = data[1];
                int roomNumber =
                        Integer.parseInt(data[2]);

                RoomCategory category =
                        RoomCategory.valueOf(data[3]);

                int days =
                        Integer.parseInt(data[4]);

                boolean paid =
                        Boolean.parseBoolean(data[5]);

                Room room =
                        new Room(
                                roomNumber,
                                category,
                                false
                        );

                Reservation reservation =
                        new Reservation(
                                id,
                                customer,
                                room,
                                days,
                                paid
                        );

                reservations.add(reservation);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return reservations;
    }
}