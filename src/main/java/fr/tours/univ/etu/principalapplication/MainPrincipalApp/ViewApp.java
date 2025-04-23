package fr.tours.univ.etu.principalapplication.MainPrincipalApp;

import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewPrincipalApp;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewApp extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(ViewPrincipalApp.class.getResource("/ViewPrincipalFxml/Principal.fxml"));
            BorderPane pane = (BorderPane) loader.load();
            Scene scene = new Scene(pane);
            stage.setScene(scene);
            stage.setTitle("ViewPrincipalApp");
            stage.show();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
