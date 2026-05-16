package com.hotel;

import com.hotel.service.HotelService;
import com.hotel.service.PaymentService;
import com.hotel.service.ReservationService;
import com.hotel.ui.DashboardView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        HotelService hotelService =
                new HotelService();

        ReservationService
                reservationService =
                new ReservationService(
                        hotelService
                );

        PaymentService
                paymentService =
                new PaymentService();

        DashboardView dashboard =
                new DashboardView(
                        hotelService,
                        reservationService,
                        paymentService
                );

        dashboard.show(stage);
    }

    public static void main(
            String[] args
    ) {

        launch(args);
    }
}