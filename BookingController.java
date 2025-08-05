
package application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class BookingController {

    @FXML
    private Label hotelNameLabel;

    @FXML
    private Button confirmBookingButton;

    @FXML
    private void handleBooking() {
        System.out.println("Booking confirmed for: " + hotelNameLabel.getText());
    }
}
