package fr.tours.univ.etu.principalapplication.Connexion;

import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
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
    * We handle the connexion of the user.<br>
    * If he logs in with the username 'admin' and the password 'admin', he is connected.
    **/
    @FXML
    void handleValidationConnexion() {

        String password ="admin";
        String username="admin";
        if(Objects.equals(passwordController.getText(), password) && Objects.equals(identifiantController.getText(), username)){
            System.out.println("Connexion OK");
            ControllerPrincipal.getInstance().disableAllButtons(false);
            PrincipalViewUtil.clearCenterItem();
        }else{
            AlertMessage.showAlert("Connexion error !","The password entered is incorrect.");
            
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initializing Connexion View");
    }
}
