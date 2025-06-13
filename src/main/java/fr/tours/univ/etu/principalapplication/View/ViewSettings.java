package fr.tours.univ.etu.principalapplication.View;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.SettingsViewUtil;
import fr.tours.univ.etu.principalapplication.Model.Settings.ModelSettings;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

/**
 * Class representing a controller for <i>SettingsView</i>. This class will<br>
 * take user interaction with SettingsView and delegate tasks to <i>ControllerPointing</i><br>
 * which and <b><i>Mediator</i></b> to manage tasks related to use interaction.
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
public class ViewSettings implements Initializable {

    /**
     * Controller to manage tasks.
     * */
    private ControllerPrincipal controller;

    /**
     * Cancel button to close <i>SettingsView</i>.
     * */
    @FXML
    private Button cancel;

    /**
     * TextField used to set IP address.
     * */
    @FXML
    private TextField ipTextField;

    /**
     * Button used to open <i>Connexion</i> with client.
     * */
    @FXML
    private Button openConnexion;

    /**
     * TextField used to set Port number.
     * */
    @FXML
    private TextField portTextField;

    /**
     * TextArea to show the <i>Last Settings</i> parameters.
     * */
    @FXML
    private TextArea textAreaIPAndPort;

    /**
     * Method called when user click on cancel button.
     * */
    @FXML
    void handleCancel() {
        controller.takeSettingsRequest("Cancel");
    }

    /**
     * Method called when user click on openConnexion button.
     * */
    @FXML
    void handleOpenConnexion() {
        controller.takeSettingsRequest("Open Connexion");
    }

    /**
     * Setter for ControllerPrincipal ( controller ).
     * @param  controller : ControllerPrincipal.
     * */
    public void setController(ControllerPrincipal controller) {
        this.controller = controller;
    }


    /**
     * Method called when <i>ViewSettings</i> start to initialize the view.
     * @param location : URL to find ViewSettings fxml file
     * @param resources : ResourceBundle
     * */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        textAreaIPAndPort.setEditable(false);
        textAreaIPAndPort.setText(SettingsViewUtil.IP_ADDRESS + "\n" + SettingsViewUtil.PORT);

        Platform.runLater(()->{
            ArrayList<ModelSettings> listSettings = DataUtil.deserialize(DataUtil.SETTING_PATH);

            if (listSettings != null && !listSettings.isEmpty()) {
                textAreaIPAndPort.setText(SettingsViewUtil.IP_ADDRESS + listSettings.getLast().getIpAddress()
                        + "\n" + SettingsViewUtil.PORT + listSettings.getLast().getPort());
            }
        });



        System.out.println("Initialize Principal View");
    }

    /**
     * Get IP address from ipTextField.
     * @return String representing an IP address.
     * */
    public String getIP() {
        return ipTextField.getText();
    }

    /**
     * Get Port from portTextField.
     * @return String representing a Port.
     * */
    public String getPort() {
        return portTextField.getText();
    }

    /**
     * Clear all TextField (ipTextField,portTextField).
     * */
    public void clearTextFields(){
        ipTextField.clear();
        portTextField.clear();
    }

    /**
     * Fill textAreaIPAndPort with a given parameters.
     * @param stringIP : String for IP address.
     * @param stringPort : String for Port.
     * */
    public void fillTextArea(String stringIP, String stringPort) {
        textAreaIPAndPort.setText(SettingsViewUtil.IP_ADDRESS + stringIP+ "\n" + SettingsViewUtil.PORT + stringPort);
    }
}
