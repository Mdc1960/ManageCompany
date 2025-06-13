package fr.tours.univ.etu.principalapplication.View.AuthenticationView;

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

/**
 * AuthenticationView class representing a view for administrators authentications.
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
public class AuthenticationView implements Initializable {

    /**
     * All Contents of AuthenticationView.
     * */
    @FXML
    private TextField usernameController;

    @FXML
    private PasswordField passwordController;

    @FXML
    private Button validateButton;

    /**
    * We handle the connexion of the user.<br>
    * If he logs in with the username 'admin' and the password 'admin', he is connected.
    **/
    @FXML
    void handleValidationAuthentication() {
        String password ="admin";
        String username="admin";
        if(Objects.equals(passwordController.getText(), password) && Objects.equals(usernameController.getText(), username)){
            System.out.println("Authentication OK");
            ControllerPrincipal.getInstance().disableAllButtons(false);
            PrincipalViewUtil.clearCenterItem();
        }else{
            AlertMessage.showAlert("Authentication error !","The username or password entered is incorrect.");
            
        }

    }

    /**
     * Method called when <i>AuthenticationView</i> start to initialize the view.
     * @param url : URL to find AuthenticationView fxml file
     * @param resourceBundle : ResourceBundle
     * */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initializing Authentication View");
    }
}
