package fr.tours.univ.etu.principalapplication.MainPrincipalApp;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Company.Company;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import java.util.ArrayList;

/**
 * MainPrincipalApp is the main class for our Principal Application.<br>
 * This class will launch the principal <code>GUI</code>.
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
public class MainPrincipalApp extends Application {

    /**
     * Method used to display our Principal Application view.
     * @param primaryStage : Root Stage
     * */
    @Override
    public void start(Stage primaryStage) {
        ControllerPrincipal controllerPrincipal = ControllerPrincipal.getInstance();
        controllerPrincipal.initAndShowPrincipalView(primaryStage);
        PrincipalViewUtil.addIcon(primaryStage, PrincipalViewUtil.POLY_COMPANY_IMAGE_PATHS);
        

        primaryStage.setOnCloseRequest(e -> {

            if (!controllerPrincipal.isConnexionOpen()){
                controllerPrincipal.closeConnexion();

            }

            DataUtil.closeInputStream();
            DataUtil.closeOutputStream();

            PrincipalViewUtil.saveAllCompanyData();

            e.consume();
            Platform.exit();
        });

    }

    /**
     * Main entry for all <code>java</code> application.
     * @param args : String[]
     * */
    public static void main(String[] args) {
        ArrayList<Company> listCompany = DataUtil.deserialize(DataUtil.ALL_COMPANY_DATA);
        System.err.println("Deserialized Company : " + listCompany);

        launch(args);

    }
}
