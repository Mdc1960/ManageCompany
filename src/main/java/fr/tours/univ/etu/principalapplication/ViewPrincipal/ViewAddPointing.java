package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.UUID;

public class ViewAddPointing {

    private ControllerPrincipal controllerPrincipal;
    public static final Stage stage = new Stage();

    private VBox vbox;
    private HBox hBoxForEmployeeId;
    private HBox hBoxButton;
    private HBox hBoxTitle;
    private ComboBox<String> comboBoxForEmployeeId;
    private Label labelForTitle;

    private Spinner<Integer> inHourSpinner;
    private Spinner<Integer> inMinuteSpinner;
    private Spinner<Integer> outHourSpinner;
    private Spinner<Integer> outMinuteSpinner;

    private GridPane grid;

    private Button addPointingButton;
    private Button closeButton;


    public void initAddPointing(){
        initContent();
        fillTimeSpinner();
        initComboBoxForEmployeeId();
        fillGridPane();
        fillHBoxForEmployeeId();
        fillHBoxTitle();
        fillHBoxButton();
        fillVBox();
        setOnActionAddPointingButton();
        setOnActionCloseButton();
    }

    private void initContent(){
        vbox = new VBox();
        hBoxForEmployeeId = new HBox();
        hBoxButton = new HBox();
        hBoxTitle = new HBox();
        comboBoxForEmployeeId =  new ComboBox<>();
        labelForTitle = new Label("Add New Pointing");
        inHourSpinner = new Spinner<>();
        inMinuteSpinner = new Spinner<>();
        outHourSpinner = new Spinner<>();
        outMinuteSpinner = new Spinner<>();
        grid = new GridPane();
        addPointingButton = new Button("Add Pointing");
        closeButton = new Button("Close");
    }

    private void fillTimeSpinner(){
        inHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0,23,8,1
        ));
        inMinuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0,55,15, 5
        ));

        outHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0,23,8,1
        ));
        outMinuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0,55,15, 5
        ));
    }

    private void initComboBoxForEmployeeId(){
        String uuid = UUID.randomUUID() + " : " + "A " + "B";
        comboBoxForEmployeeId.getItems().add(uuid);
    }

    private void fillGridPane(){
        grid.add(inHourSpinner, 0, 0);
        grid.add(inMinuteSpinner, 1, 0);
        grid.add(outHourSpinner, 0, 1);
        grid.add(outMinuteSpinner, 1, 1);

        inHourSpinner.setPadding(new Insets(5,5,5,5));
        inMinuteSpinner.setPadding(new Insets(5,5,5,5));
        outHourSpinner.setPadding(new Insets(5,5,5,5));
        outMinuteSpinner.setPadding(new Insets(5,5,5,5));


        grid.setAlignment(Pos.CENTER);
    }

    private void fillHBoxForEmployeeId(){
        hBoxForEmployeeId.getChildren().add(comboBoxForEmployeeId);
        hBoxForEmployeeId.setSpacing(10);
        hBoxForEmployeeId.setAlignment(Pos.CENTER);
        comboBoxForEmployeeId.setCursor(Cursor.HAND);
    }

    private void fillHBoxTitle(){
        hBoxTitle.getChildren().add(labelForTitle);
        hBoxTitle.setSpacing(10);
        hBoxTitle.setAlignment(Pos.CENTER);

        labelForTitle.setStyle("-fx-font-family: Elephant;" +
                "-fx-font-size: 15px");
    }

    private void fillHBoxButton(){

        hBoxButton.getChildren().addAll(addPointingButton, closeButton);
        hBoxButton.setSpacing(50);
        hBoxButton.setAlignment(Pos.CENTER);

        addPointingButton.setPrefWidth(90);
        closeButton.setPrefWidth(90);

        addPointingButton.setCursor(Cursor.HAND);
        closeButton.setCursor(Cursor.HAND);

        addPointingButton.setStyle("-fx-font-family: Georgia;" +
                "-fx-title-side: 10px;" +
                "-fx-background-color: #CE1");

        closeButton.setStyle("-fx-font-family: Georgia;" +
                "-fx-title-side: 10px;" +
                "-fx-background-color: #FA2");
    }

    private void fillVBox(){
        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxForEmployeeId,
                grid,
                hBoxButton
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(25);
        vbox.setStyle("-fx-background-color: #AE25");
    }

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    public void showAddPointing(){

        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Add Pointing");
        stage.setHeight(300);
        stage.setWidth(350);
        stage.setResizable(false);
        stage.show();
    }

    private void setOnActionAddPointingButton(){
        addPointingButton.setOnAction(event -> {
            controllerPrincipal.takeAddPointingRequest("Add Button");
        });
    }

    private void setOnActionCloseButton(){
        closeButton.setOnAction(event -> {
            controllerPrincipal.takeAddPointingRequest("Close Button");
        });
    }

}
