package fr.tours.univ.etu.principalapplication.Connexion;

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

    @FXML
    void handleValidationConnexion() {
        String password ="admin";
        String identifiant="admin";
        if(Objects.equals(passwordController.getText(), password) && Objects.equals(identifiantController.getText(), identifiant)){
            System.out.println("Connexion OK");


        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initializing Connexion View");
    }
}