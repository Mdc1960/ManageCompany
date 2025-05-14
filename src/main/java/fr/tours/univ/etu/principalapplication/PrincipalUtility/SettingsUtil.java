package fr.tours.univ.etu.principalapplication.PrincipalUtility;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Settings.SettingsView;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class SettingsUtil {

    public static final String CANCEL = "Cancel";
    public static final String OPEN_CONNEXION = "Open Connexion";
    public static final String IP_ADDRESS = "Last IP Address : ";
    public static final String PORT = "Last Port : ";

    public static final int MIN_PORT_LENGTH = 1;
    public static final int ZERO = 0;
    public static final int ONE = 1;
    public static final String IP_STRING_PATTERN = "[a-z]+";
    public static final String IP_STRING_UP_PATTERN = "[A-Z]+";
    public static final String IP_NUMBER_PATTERN = "[0-9.]+";
    public static final String IP_CANNOT_START_WITH_ZERO = "0";
    public static final String IP_CANNOT_START_OR_END_WITH_DOT = ".";

    public static final Stage settingStage = new Stage() ;

    //public static final String pattern = "{e21e7683-917b-432e-850f-0d28a3e1a67b={OUT=10-04-2025, 07:30}}";


    private static AnchorPane anchorPane;
    private static SettingsView settingsView;

    public static void initSettingsView(ControllerPrincipal controllerPrincipal) {
        try{

            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(SettingsUtil.class.getResource("/ViewPrincipalFxml/Settings.fxml"));

            anchorPane = fxmlLoader.load();
            settingsView = (SettingsView) fxmlLoader.getController();

            settingsView.setController(controllerPrincipal);
            controllerPrincipal.setSettingsView(settingsView);

        } catch (IOException e) {
            System.err.println("Error while loading Settings.fxml : " + e.getMessage() + " : " + e.getCause());
        }
    }

    public static void showSettingsView(Stage stage) {

        Scene scene = new Scene(anchorPane);
        stage.setScene(scene);
        stage.setTitle("Settings");
        stage.setResizable(false);

        stage.show();

    }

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
                    String[] time = {dateTime[0].replace(" ",""),dateTime[1].replace(" ","")};
                    currentList.addAll(Arrays.asList(time));
                }
            }

        }
        return currentList;
    }

    public static AnchorPane getAnchorPane() {
        return anchorPane;
    }
    public static SettingsView getSettingsView() {
        return settingsView;
    }
}
