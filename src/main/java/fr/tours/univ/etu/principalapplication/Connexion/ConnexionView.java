package fr.tours.univ.etu.principalapplication.Connexion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class ConnexionView implements Initializable {

    @FXML
    private TextField identifiantController;

    @FXML
    private TextField passwordController;

    @FXML
    private Button validateButton;

    @FXML
    void handleValidationConnexion() {
        String password ="password";
        String identifiant="identifiant";
        if(passwordController.getText()==password && identifiantController.getText()==identifiant){
            System.out.println("Connexion OK");


        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initializing Connexion View");
    }
}