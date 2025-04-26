package fr.tours.univ.etu.principalapplication.PrincipalUtility;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewPrincipalApp;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class PrincipalUtil {

    /**
     * Path to find Icon for our PointingApplication.
     * */
    public static final String ICON_IMAGE_PATH = "/Images/iconPolytech.jpg";

    public static final String SETTING = "Settings";
    public static final String EMPLOYEE = "Employee";
    public static final String DEPARTMENT = "Department";
    public static final String CHECK_IN_OUT = "CheckInOut";


    private static BorderPane borderPane;
    private static ViewPrincipalApp viewPrincipalApp;

    public static void initPrincipalView(ControllerPrincipal controllerPrincipal) {
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(ViewPrincipalApp.class.getResource("/ViewPrincipalFxml/Principal.fxml"));
            borderPane = (BorderPane) loader.load();
            viewPrincipalApp = loader.getController();

            viewPrincipalApp.setControllerPrincipal(controllerPrincipal);

            controllerPrincipal.setViewPrincipal(viewPrincipalApp);

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void showPrincipalView(Stage stage) {

        Scene scene = new Scene(borderPane);
        stage.setScene(scene);
        stage.setTitle("Settings");
        stage.setResizable(false);
        stage.show();

    }


    /**
     * Add an icon on a stage.
     * @param stage Stage in which the icon will be displayed : Stage.
     * @param path Path to the icon image : String.
     * */
    public static void addIcon(Stage stage, String path){
        Platform.runLater(()->{
            try {
                stage.getIcons().add(new Image(Objects.requireNonNull(PrincipalUtil.class.getResourceAsStream(path))));
            }catch (NullPointerException e){
                System.err.println("Error while loading icon : " + e.getMessage() + " : " + e.getCause());
            }
        });
    }
}
