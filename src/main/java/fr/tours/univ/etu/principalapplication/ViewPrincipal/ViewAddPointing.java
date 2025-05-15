package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.time.LocalDate;
import java.util.Objects;

public class ViewAddPointing {

    private ControllerPrincipal controllerPrincipal;
    public static final Stage stage = new Stage();

    private VBox vbox;
    private HBox hBoxForEmployeeId;
    private HBox hBoxButton;
    private HBox hBoxTitle;
    private HBox hBoxGrid;
    private ComboBox<String> comboBoxForEmployeeId;
    private ComboBox<String> comboBoxInOut;
    private Label inOutLabel;
    private Label labelForTitle;

    private Label timeLabel;

    private Spinner<Integer> hourSpinner;
    private Spinner<Integer> minuteSpinner;


    private GridPane grid;
    private DatePicker datePicker;
    private Label dateLabel;

    private Button addPointingButton;
    private Button closeButton;

    private static final int minHour = 0;
    private static final int maxHour = 23;
    private static final int initHourValue = 8;
    private static final int stepHour = 1;

    private static final int minMinute = 0;
    private static final int maxMinute = 55;
    private static final int initMinuteValue = 15;
    private static final int stepMinute = 5;


    private static final int firstColumn = 0;
    private static final int secondColumn = 1;
    private static final int thirdColumn = 2;

    private static final int firstRow = 0;
    private static final int secondRow = 1;
    private static final int thirdRow = 2;


    private static final int insetValue = 5;
    private static final int spinnerWidth = 75;


    private static final int gridHGap = 10;
    private static final int gridVGap = 10;


    private static final int hBoxForIdSpacing = 10;
    private static final int hBoxTitleSpacing = 10;
    private static final int hBoxButtonSpacing = 50;
    private static final int hBoxGridSpacing = 10;
    private static final int vBoxSpacing = 25;




    private static final int buttonWidth = 90;
    private static final int stageWidth = 450;
    private static final int stageHeight = 325;



    public void initAddPointing(){
        initContent();
        fillTimeSpinner();
        initComboBoxForEmployeeId();
        fillGridPane();
        fillHBoxForEmployeeId();
        fillHBoxGrid();
        fillHBoxTitle();
        fillHBoxButton();
        fillVBox();
        setOnActionAddPointingButton();
        setOnActionCloseButton();
        initComboBoxInOut();
    }

    private void initContent(){
        vbox = new VBox();
        hBoxForEmployeeId = new HBox();
        hBoxButton = new HBox();
        hBoxTitle = new HBox();
        hBoxGrid = new HBox();
        comboBoxForEmployeeId =  new ComboBox<>();
        comboBoxInOut = new ComboBox<>();
        inOutLabel = new Label("Check In/Out : ");
        labelForTitle = new Label("Add New Pointing");
        timeLabel = new Label("Pointing Time : ");
        hourSpinner = new Spinner<>();
        minuteSpinner = new Spinner<>();
        grid = new GridPane();
        addPointingButton = new Button("Add",PrincipalUtil.getImageView(PrincipalUtil.ADD_IMAGE_PATHS));
        closeButton = new Button("Close",PrincipalUtil.getImageView(PrincipalUtil.CLOSE_IMAGE_PATHS));
        datePicker = new DatePicker(LocalDate.now());

        dateLabel = new Label("Pointing Date :");

    }

    private void fillTimeSpinner(){
        hourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                minHour,maxHour,initHourValue,stepHour
        ));
        minuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                minMinute,maxMinute,initMinuteValue, stepMinute
        ));

    }

    private void initComboBoxForEmployeeId(){
        fillComboBoxWithEmployee();
    }

    private void initComboBoxInOut(){
        String in = "IN";
        String out = "OUT";

        if (!comboBoxInOut.getItems().contains(in) && !comboBoxInOut.getItems().contains(out)){
            comboBoxInOut.getItems().addAll(in,out);
        }
        comboBoxInOut.setValue(comboBoxInOut.getItems().getFirst());
    }

    private void fillGridPane(){
        grid.add(timeLabel, firstColumn, firstRow);
        grid.add(hourSpinner, secondColumn, firstRow);
        grid.add(minuteSpinner, thirdColumn, firstRow);


        hourSpinner.setPadding(new Insets(insetValue));
        minuteSpinner.setPadding(new Insets(insetValue));
        datePicker.setPadding(new Insets(10));
        datePicker.setEditable(false);


        hourSpinner.setPrefWidth(spinnerWidth);
        minuteSpinner.setPrefWidth(spinnerWidth);


        grid.setHgap(gridHGap);
        grid.setVgap(gridVGap);

        grid.setAlignment(Pos.CENTER);

        grid.add(dateLabel, firstColumn,secondRow );
        grid.add(datePicker, secondColumn, secondRow,2,1);
        grid.add(inOutLabel, firstColumn,thirdRow);
        grid.add(comboBoxInOut, secondColumn,thirdRow,2,1);

    }
    public LocalDate getSelectDate(){
        return datePicker.getValue();
    }

    public String getCheckInOutValue(){
        return comboBoxInOut.getValue();
    }


    private void fillHBoxForEmployeeId(){
        hBoxForEmployeeId.getChildren().add(comboBoxForEmployeeId);
        hBoxForEmployeeId.setSpacing(hBoxForIdSpacing);
        hBoxForEmployeeId.setAlignment(Pos.CENTER);
        comboBoxForEmployeeId.setCursor(Cursor.HAND);
    }

    private void fillHBoxTitle(){
        hBoxTitle.getChildren().add(labelForTitle);
        hBoxTitle.setSpacing(hBoxTitleSpacing);
        hBoxTitle.setAlignment(Pos.CENTER);

        labelForTitle.setStyle("-fx-font-family: Elephant;" +
                "-fx-font-size: 15px");
    }

    private void fillHBoxGrid(){
        hBoxGrid.getChildren().add(grid);
        hBoxGrid.setSpacing(hBoxGridSpacing);
        hBoxGrid.setAlignment(Pos.CENTER);
    }

    private void fillHBoxButton(){

        hBoxButton.getChildren().addAll(addPointingButton, closeButton);
        hBoxButton.setSpacing(hBoxButtonSpacing);
        hBoxButton.setAlignment(Pos.CENTER);

        addPointingButton.setPrefWidth(buttonWidth);
        closeButton.setPrefWidth(buttonWidth);

        addPointingButton.setCursor(Cursor.HAND);
        closeButton.setCursor(Cursor.HAND);

        addPointingButton.setStyle("-fx-font-family: Georgia;" +
                "-fx-title-side: 10px;" +
                "-fx-background-color: #CE1");

        closeButton.setStyle("-fx-font-family: Georgia;" +
                "-fx-title-side: 10px;" +
                "-fx-background-color: #FA2");

        addPointingButton.setContentDisplay(ContentDisplay.LEFT);
        closeButton.setContentDisplay(ContentDisplay.LEFT);


    }


    private void fillVBox(){
        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxForEmployeeId,
                hBoxGrid,
                hBoxButton
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(vBoxSpacing);
        vbox.setStyle("-fx-background-color: #AE25");
    }

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    public void showAddPointing(){

        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Add Pointing");
        stage.setHeight(stageHeight);
        stage.setWidth(stageWidth);
        stage.setResizable(false);
        PrincipalUtil.addIcon(stage,PrincipalUtil.ICON_IMAGE_PATH);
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

    private void fillComboBoxWithEmployee(){

        controllerPrincipal.fillComboBoxWithEmployee();

    }

    public void addEmployeeToComboBox(String employeeInfo){
        comboBoxForEmployeeId.getItems().add(employeeInfo);
    }

    public String getUuidEmployee() {
        return comboBoxForEmployeeId.getValue();
    }

    public int getInHour() {
        return hourSpinner.getValue();
    }

    public int getInMinute() {
        return minuteSpinner.getValue();
    }

}
