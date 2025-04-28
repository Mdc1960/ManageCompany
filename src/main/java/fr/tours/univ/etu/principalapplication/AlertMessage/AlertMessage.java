package fr.tours.univ.etu.principalapplication.AlertMessage;

import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.scene.control.Alert;

/**
 * Representing a visual <i>alert</i> message. (i.e : Warning alert).
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class AlertMessage {

    /**
     * Method used to display an alert message.
     *
     * @param alertType : Alert.AlertType.
     * @param title : String representing the alert title.
     * @param header : String for header message.
     * @param content : String content of the alert.
     * */
    public static void setAlert(Alert.AlertType alertType, String title, String header, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);


        alert.getDialogPane().setStyle("-fx-background-color: #EE99");

        alert.showAndWait();
    }

    public static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
