package com.hotel.ui;

import com.hotel.model.Reservation;
import com.hotel.model.RoomCategory;
import com.hotel.service.HotelService;
import com.hotel.service.PaymentService;
import com.hotel.service.ReservationService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BookingView {

    private final HotelService hotelService;
    private final ReservationService reservationService;
    private final PaymentService paymentService;

    public BookingView(
            HotelService hotelService,
            ReservationService reservationService,
            PaymentService paymentService
    ) {

        this.hotelService = hotelService;
        this.reservationService = reservationService;
        this.paymentService = paymentService;
    }

    public void show() {

        Stage stage = new Stage();

        stage.setOnShown(e -> stage.getScene().getRoot().requestFocus());

        Label title =
                new Label("Book Hotel Room");

        title.getStyleClass()
                .add("title-label");

        TextField nameField =
                new TextField();

        nameField.setPromptText(
                "Customer Name"
        );

        ComboBox<RoomCategory>
                categoryBox =
                new ComboBox<>();

        categoryBox.getItems()
                .addAll(
                        RoomCategory.values()
                );

        categoryBox.setPromptText(
                "Select Room Category"
        );

        Spinner<Integer> daysSpinner =
                new Spinner<>(1, 30, 1);

        Button bookButton =
                new Button(
                        "Book Now"
                );

        Label result =
                new Label();

        bookButton.setOnAction(e -> {

            String name =
                    nameField.getText();

            RoomCategory category =
                    categoryBox.getValue();

            int days =
                    daysSpinner.getValue();

            if (name.isEmpty()
                    || category == null) {

                result.setText(
                        "Fill all fields."
                );

                return;
            }

            Reservation reservation =
                    reservationService
                            .createReservation(
                                    name,
                                    category,
                                    days
                            );

            if (reservation == null) {

                result.setText(
                        "No rooms available."
                );

                return;
            }

            PaymentView paymentView =
                    new PaymentView(
                            reservation,
                            paymentService,
                            reservationService
                    );

            paymentView.show();

            stage.close();
        });

        VBox layout =
                new VBox(15);

        layout.setPadding(
                new Insets(30)
        );

        layout.getChildren()
                .addAll(
                        title,
                        nameField,
                        categoryBox,
                        daysSpinner,
                        bookButton,
                        result
                );

        Scene scene =
                new Scene(
                        layout,
                        450,
                        400
                );

        scene.getStylesheets()
                .add(
                        getClass()
                                .getResource(
                                        "/styles/style.css")
                                .toExternalForm()
                );

        stage.setTitle(
                "Book Room"
        );

        stage.setScene(scene);

        stage.show();
    }
}