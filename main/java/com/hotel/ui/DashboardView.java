package com.hotel.ui;

import com.hotel.service.HotelService;
import com.hotel.service.PaymentService;
import com.hotel.service.ReservationService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardView {

    private final HotelService hotelService;
    private final ReservationService reservationService;
    private final PaymentService paymentService;

    public DashboardView(
            HotelService hotelService,
            ReservationService reservationService,
            PaymentService paymentService
    ) {

        this.hotelService = hotelService;
        this.reservationService = reservationService;
        this.paymentService = paymentService;
    }

    public void show(Stage stage) {

        Label title =
                new Label("HOTEL RESERVATION SYSTEM");

        title.getStyleClass()
                .add("title-label");

        Button bookButton =
                new Button("Book Room");

        Button reservationsButton =
                new Button("View Reservations");

        Button exitButton =
                new Button("Exit");

        bookButton.setMaxWidth(
                Double.MAX_VALUE);

        reservationsButton.setMaxWidth(
                Double.MAX_VALUE);

        exitButton.setMaxWidth(
                Double.MAX_VALUE);

        bookButton.setOnAction(e -> {

            BookingView bookingView =
                    new BookingView(
                            hotelService,
                            reservationService,
                            paymentService
                    );

            bookingView.show();
        });

        reservationsButton
                .setOnAction(e -> {

                    ReservationView view =
                            new ReservationView(
                                    reservationService
                            );

                    view.show();
                });

        exitButton.setOnAction(
                e -> stage.close()
        );

        VBox layout = new VBox(20);

        layout.setAlignment(
                Pos.CENTER
        );

        layout.setPadding(
                new Insets(40)
        );

        layout.getChildren().addAll(
                title,
                bookButton,
                reservationsButton,
                exitButton
        );

        Scene scene =
                new Scene(layout,
                        900,
                        600);

        scene.getStylesheets().add(
                getClass()
                        .getResource(
                                "/styles/style.css")
                        .toExternalForm()
        );

        stage.setTitle(
                "Hotel Reservation System"
        );

        stage.setScene(scene);

        stage.show();
    }
}