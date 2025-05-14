package fr.tours.univ.etu.principalapplication.Connexion;

import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;
public class ConnexionView implements Initializable {

    @FXML
    private TextField identifiantController;

    @FXML
    private PasswordField passwordController;

    @FXML
    private Button validateButton;

    /**
    * We handle the connexion of the user.
    **/
    @FXML
    void handleValidationConnexion() {
        /**
         * If he logs in with the username 'admin' and the password 'admin', he is connected.

         **/
        String password ="admin";
        String username="admin";
        if(Objects.equals(passwordController.getText(), password) && Objects.equals(identifiantController.getText(), username)){
            System.out.println("Connexion OK");
            ControllerPrincipal.getInstance().disableAllButtons(false);
            PrincipalUtil.clearCenterItem();
        }else{
            AlertMessage.showAlert("Connexion error !","The password entered is incorrect.");
            //PrincipalUtil.clearCenterItem();
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initializing Connexion View");
    }
}