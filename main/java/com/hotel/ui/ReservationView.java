package com.hotel.ui;

import com.hotel.model.Reservation;
import com.hotel.service.ReservationService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ReservationView {

    private final ReservationService
            reservationService;

    public ReservationView(
            ReservationService reservationService
    ) {

        this.reservationService =
                reservationService;
    }

    public void show() {

        Stage stage =
                new Stage();

        Label title =
                new Label(
                        "Reservations"
                );

        title.getStyleClass()
                .add("title-label");

        TableView<Reservation>
                table =
                new TableView<>();

        TableColumn<Reservation, String>
                idColumn =
                new TableColumn<>("ID");

        idColumn.setCellValueFactory(
                data ->
                        new SimpleStringProperty(
                                data.getValue()
                                        .getReservationId()
                        )
        );

        TableColumn<Reservation, String>
                customerColumn =
                new TableColumn<>(
                        "Customer"
                );

        customerColumn
                .setCellValueFactory(
                        data ->
                                new SimpleStringProperty(
                                        data.getValue()
                                                .getCustomerName()
                                )
                );

        TableColumn<Reservation, String>
                roomColumn =
                new TableColumn<>(
                        "Room"
                );

        roomColumn
                .setCellValueFactory(
                        data ->
                                new SimpleStringProperty(
                                        String.valueOf(
                                                data.getValue()
                                                        .getRoom()
                                                        .getRoomNumber()
                                        )
                                )
                );

        TableColumn<Reservation, String>
                categoryColumn =
                new TableColumn<>(
                        "Category"
                );

        categoryColumn
                .setCellValueFactory(
                        data ->
                                new SimpleStringProperty(
                                        data.getValue()
                                                .getRoom()
                                                .getCategory()
                                                .toString()
                                )
                );

        TableColumn<Reservation, String>
                paidColumn =
                new TableColumn<>(
                        "Paid"
                );

        paidColumn
                .setCellValueFactory(
                        data ->
                                new SimpleStringProperty(
                                        data.getValue()
                                                .isPaid()
                                                ? "YES"
                                                : "NO"
                                )
                );

        table.getColumns()
                .addAll(
                        idColumn,
                        customerColumn,
                        roomColumn,
                        categoryColumn,
                        paidColumn
                );

        table.setItems(
                FXCollections
                        .observableArrayList(
                                reservationService
                                        .getReservations()
                        )
        );

        Button cancelButton =
                new Button(
                        "Cancel Reservation"
                );

        cancelButton
                .setOnAction(e -> {

                    Reservation selected =
                            table
                                    .getSelectionModel()
                                    .getSelectedItem();

                    if (selected != null) {

                        reservationService
                                .cancelReservation(
                                        selected
                                );

                        table.setItems(
                                FXCollections
                                        .observableArrayList(
                                                reservationService
                                                        .getReservations()
                                        )
                        );
                    }
                });

        VBox layout =
                new VBox(15);

        layout.setPadding(
                new Insets(20)
        );

        layout.getChildren()
                .addAll(
                        title,
                        table,
                        cancelButton
                );

        Scene scene =
                new Scene(
                        layout,
                        850,
                        500
                );

        scene.getStylesheets()
                .add(
                        getClass()
                                .getResource(
                                        "/styles/style.css"
                                )
                                .toExternalForm()
                );

        stage.setTitle(
                "Reservations"
        );

        stage.setScene(scene);

        stage.show();
    }
}