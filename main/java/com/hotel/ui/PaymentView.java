package com.hotel.ui;

import com.hotel.model.Reservation;
import com.hotel.service.PaymentService;
import com.hotel.service.ReservationService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PaymentView {

    private final Reservation reservation;
    private final PaymentService paymentService;
    private final ReservationService reservationService;

    public PaymentView(
            Reservation reservation,
            PaymentService paymentService,
            ReservationService reservationService
    ) {

        this.reservation =
                reservation;

        this.paymentService =
                paymentService;

        this.reservationService =
                reservationService;
    }

    public void show() {

        Stage stage =
                new Stage();

        Label title =
                new Label("Payment");

        title.getStyleClass()
                .add("title-label");

        Label amount =
                new Label(
                        "Total: $" +
                                reservation
                                        .getTotalPrice()
                );

        ComboBox<String>
                paymentMethod =
                new ComboBox<>();

        paymentMethod
                .getItems()
                .addAll(
                        "Card",
                        "Cash",
                        "Bank Transfer"
                );

        Button payButton =
                new Button(
                        "Pay Now"
                );

        Label result =
                new Label();

        payButton.setOnAction(e -> {

            String method =
                    paymentMethod
                            .getValue();

            if (method == null) {

                result.setText(
                        "Choose payment."
                );

                return;
            }

            boolean success =
                    paymentService
                            .processPayment(
                                    reservation,
                                    method
                            );

            if (success) {

                reservationService
                        .save();

                result.setText(
                        "Payment Successful!"
                );

            } else {

                result.setText(
                        "Payment Failed"
                );
            }
        });

        VBox layout =
                new VBox(15);

        layout.setPadding(
                new Insets(30));

        layout.getChildren()
                .addAll(
                        title,
                        amount,
                        paymentMethod,
                        payButton,
                        result
                );

        Scene scene =
                new Scene(
                        layout,
                        400,
                        300
                );

        scene.getStylesheets()
                .add(
                        getClass()
                                .getResource(
                                        "/styles/style.css")
                                .toExternalForm()
                );

        stage.setScene(scene);

        stage.show();
    }
}