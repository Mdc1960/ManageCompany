package fr.tours.univ.etu.principalapplication.Settings;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class SettingsView implements Initializable {

    private ControllerPrincipal controller;

    @FXML
    private Button cancel;

    @FXML
    private TextField ipTextField;

    @FXML
    private Button openConnexion;

    @FXML
    private TextField portTextField;

    @FXML
    private TextArea textAreaIPAndPort;

    @FXML
    void handleCancel(ActionEvent event) {
        controller.takeRequest("Cancel");
    }

    @FXML
    void handleOpenConnexion(ActionEvent event) {
        controller.takeRequest("Open Connexion");
    }

    public void setController(ControllerPrincipal controller) {
        this.controller = controller;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        textAreaIPAndPort.setEditable(false);
        System.out.println("Initialize Principal View");
    }
}
