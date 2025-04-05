package fr.tours.univ.etu.principalapplication.AlertMessage;

import javafx.scene.control.Alert;

public class AlertMessage {

    public static void setAlert(Alert.AlertType alertType, String title, String header, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);


        alert.getDialogPane().setStyle("-fx-background-color: #EE99");

        alert.showAndWait();
    }
}
