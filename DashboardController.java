
package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private void handleBookNow(ActionEvent event) {
        try {
            Parent bookingRoot = FXMLLoader.load(getClass().getResource("SECOND YEAR FINAL PROJECT/src/application/booking.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Book a Room");
            stage.setScene(new Scene(bookingRoot));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        try {
            Parent loginRoot = FXMLLoader.load(getClass().getResource("SECOND YEAR FINAL PROJECT/src/application/login.fxml"));
            Stage stage = (Stage)((javafx.scene.Node)event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(loginRoot));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
