package fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage;

import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.Optional;

/**
 * Representing a visual <i>alert</i> message. (i.e : Warning alert).
 *
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class AlertMessage {

    /**
     * Option used to take a return value of an <i>alert</i>.
     * */
    public static Optional<ButtonType> option;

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

        String alertIcon = "";

        switch(alertType) {
            case INFORMATION:
                alertIcon = PrincipalViewUtil.ICON_IMAGE_PATH_FOR_ALERT_INFO;
                break;
            case ERROR:
                alertIcon = PrincipalViewUtil.ICON_IMAGE_PATH_FOR_ALERT_WARNING;
                break;
            case CONFIRMATION:
                alertIcon = PrincipalViewUtil.ICON_IMAGE_PATH_FOR_ALERT_CONF;
                break;
            case WARNING:
                alertIcon = PrincipalViewUtil.ICON_IMAGE_PATH_FOR_ISSUES;
                break;
            default:
                break;
        }

        PrincipalViewUtil.addIcon((Stage)alert.getDialogPane().getScene().getWindow(), alertIcon);

        option = alert.showAndWait();
    }

    /**
     * Method used to display a <i>WARNING</i> alert message.
     *
     * @param title : String
     * @param message : String representing a display message
     * */
    public static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        PrincipalViewUtil.addIcon((Stage)alert.getDialogPane().getScene().getWindow(), PrincipalViewUtil.ICON_IMAGE_PATH_FOR_ISSUES);
        alert.showAndWait();
    }

    /**
     * Method used to display a <i>ERROR</i> alert message.
     *
     * @param message : String representing a display message
     * */
    public static void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        PrincipalViewUtil.addIcon((Stage)alert.getDialogPane().getScene().getWindow(), PrincipalViewUtil.ICON_IMAGE_PATH_FOR_ALERT_WARNING);
        alert.showAndWait();
    }

}
