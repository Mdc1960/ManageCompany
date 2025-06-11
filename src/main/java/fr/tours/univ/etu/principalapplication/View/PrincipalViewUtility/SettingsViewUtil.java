package fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.View.ViewSettings;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * SettingsUtil utility class for Settings.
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
public class SettingsViewUtil {

    /**
     * A static final <i>String</i> representing Cancel <br>
     * request. (<code>CANCEL</code>)
     * */
    public static final String CANCEL = "Cancel";

    /**
     * A static final <i>String</i> representing Open Connexion <br>
     * request. (<code>OPEN_CONNEXION</code>)
     * */
    public static final String OPEN_CONNEXION = "Open Connexion";

    /**
     * A static final <i>String</i> representing Last IP Address : <br>
     * text. (<code>IP_ADDRESS</code>)
     * */
    public static final String IP_ADDRESS = "Last IP Address : ";

    /**
     * A static final <i>String</i> representing Last Port : <br>
     * text. (<code>PORT</code>)
     * */
    public static final String PORT = "Last Port : ";

    /**
     * A static final <i>integer</i> representing zero <br>
     * digit. (<code>ZERO</code>)
     * */
    public static final int ZERO = 0;

    /**
     * A static final <i>integer</i> representing one <br>
     * digit. (<code>ONE</code>)
     * */
    public static final int ONE = 1;

    /**
     * A static final <i>String</i> representing IP address <br>
     * pattern [a-z]+. (<code>IP_STRING_PATTERN</code>)
     * */
    public static final String IP_STRING_PATTERN = "[a-z]+";

    /**
     * A static final <i>String</i> representing IP address <br>
     * pattern [A-Z]+. (<code>IP_STRING_PATTERN</code>)
     * */
    public static final String IP_STRING_UP_PATTERN = "[A-Z]+";

    /**
     * A static final <i>String</i> representing IP address <br>
     * pattern [0-9.]+. (<code>IP_STRING_PATTERN</code>)
     * */
    public static final String IP_NUMBER_PATTERN = "[0-9.]+";

    /**
     * A static final <i>String</i> representing zero <br>
     * digit. (<code>IP_CANNOT_START_WITH_ZERO</code>)
     * */
    public static final String IP_CANNOT_START_WITH_ZERO = "0";

    /**
     * A static final <i>String</i> representing a <br>
     * dot. (<code>IP_CANNOT_START_OR_END_WITH_DOT</code>)
     * */
    public static final String IP_CANNOT_START_OR_END_WITH_DOT = ".";

    /**
     * Stage to show Settings view.
     * */
    public static final Stage settingStage = new Stage() ;

    /**
     * Root anchorPane for settings view.
     * */
    private static AnchorPane anchorPane;

    /**
     * An instance of SettingsView.
     * */
    private static ViewSettings settingsView;

    /**
     * Method used to initialize settings view.
     * @param controllerPrincipal : ControllerPrincipal
     * */
    public static void initSettingsView(ControllerPrincipal controllerPrincipal) {
        try{

            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(SettingsViewUtil.class.getResource("/ViewPrincipalFxml/Settings.fxml"));

            anchorPane = fxmlLoader.load();
            settingsView = (ViewSettings) fxmlLoader.getController();

            settingsView.setController(controllerPrincipal);
            controllerPrincipal.setSettingsView(settingsView);

        } catch (IOException e) {
            System.err.println("Error while loading Settings.fxml : " + e.getMessage() + " : " + e.getCause());
        }
    }

    /**
     * Method used to show settings view.
     * @param stage : Stage
     * */
    public static void showSettingsView(Stage stage) {
        stage.close();
        Scene scene = new Scene(anchorPane);
        stage.setScene(scene);
        stage.setTitle("Settings");
        stage.setResizable(false);

        stage.show();

    }

    /**
     * Method used to parse employee pointing from Pointing Application.
     * @param stringPointing : String
     * @return {@code ArrayList<String>} : ArrayList
     * */
    public static ArrayList<String> parseEmployeePointing(String stringPointing){
        ArrayList<String> currentList = new ArrayList<>();

        String[] strings = stringPointing.split("=");
        String[] dateTime = {};

        for (String s : strings){
            if (s.contains("{")){
                s = s.replace("{","");
                if (!s.equals("IN/OUT")){
                    currentList.add(s);
                }

            }
            if (s.contains("}")){
                s = s.replace("}","");
                if (s.contains(",")){
                    dateTime = s.split(",");
                    String[] time = {dateTime[ZERO].replace(" ",""),dateTime[ONE].replace(" ","")};
                    currentList.addAll(Arrays.asList(time));
                }
            }

        }
        return currentList;
    }

    /**
     * Getter for settings view anchorPane.
     * @return {@code anchorPane} : AnchorPane
     * */
    public static AnchorPane getAnchorPane() {
        return anchorPane;
    }

    /**
     * Getter for settingsView.
     * @return {@code settingsView} : SettingsView
     * */
    public static ViewSettings getSettingsView() {
        return settingsView;
    }
}
