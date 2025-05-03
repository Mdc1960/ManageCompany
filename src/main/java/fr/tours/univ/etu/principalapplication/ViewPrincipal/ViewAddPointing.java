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

import java.util.Objects;
import java.util.UUID;

public class ViewAddPointing {

    private ControllerPrincipal controllerPrincipal;
    public static final Stage stage = new Stage();

    private VBox vbox;
    private HBox hBoxForEmployeeId;
    private HBox hBoxButton;
    private HBox hBoxTitle;
    private HBox hBoxGrid;
    private ComboBox<String> comboBoxForEmployeeId;
    private Label labelForTitle;

    private Label inTimeLabel;
    private Label outTimeLabel;

    private Spinner<Integer> inHourSpinner;
    private Spinner<Integer> inMinuteSpinner;
    private Spinner<Integer> outHourSpinner;
    private Spinner<Integer> outMinuteSpinner;

    private GridPane grid;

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


    private static final int insetValue = 5;
    private static final int spinnerWidth = 75;


    private static final int gridHGap = 10;
    private static final int gridVGap = 10;


    private static final int hBoxForIdSpacing = 10;
    private static final int hBoxTitleSpacing = 10;
    private static final int hBoxButtonSpacing = 50;
    private static final int hBoxGridSpacing = 10;
    private static final int vBoxSpacing = 25;

    private static final int buttonImageWidth = 25;
    private static final int buttonImageHeight = 20;


    private static final int buttonWidth = 90;
    private static final int stageWidth = 450;
    private static final int stageHeight = 300;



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
    }

    private void initContent(){
        vbox = new VBox();
        hBoxForEmployeeId = new HBox();
        hBoxButton = new HBox();
        hBoxTitle = new HBox();
        hBoxGrid = new HBox();
        comboBoxForEmployeeId =  new ComboBox<>();
        labelForTitle = new Label("Add New Pointing");
        inTimeLabel = new Label("Start Time : ");
        outTimeLabel = new Label("End Time : ");
        inHourSpinner = new Spinner<>();
        inMinuteSpinner = new Spinner<>();
        outHourSpinner = new Spinner<>();
        outMinuteSpinner = new Spinner<>();
        grid = new GridPane();
        if (getImageView(PrincipalUtil.ADD_IMAGE_PATHS) != null){
            addPointingButton = new Button("Add",getImageView(PrincipalUtil.ADD_IMAGE_PATHS));
        }
        if (getImageView(PrincipalUtil.CLOSE_IMAGE_PATHS) != null){
            closeButton = new Button("Close",getImageView(PrincipalUtil.CLOSE_IMAGE_PATHS));
        }

    }

    private void fillTimeSpinner(){
        inHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                minHour,maxHour,initHourValue,stepHour
        ));
        inMinuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                minMinute,maxMinute,initMinuteValue, stepMinute
        ));

        outHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                minHour,maxHour,initHourValue,stepHour
        ));
        outMinuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                minMinute,maxMinute,initMinuteValue, stepMinute
        ));
    }

    private void initComboBoxForEmployeeId(){
        String uuid = UUID.randomUUID() + " : " + "A " + "B";
        comboBoxForEmployeeId.getItems().add(uuid);
    }

    private void fillGridPane(){
        grid.add(inTimeLabel, firstColumn, firstRow);
        grid.add(outTimeLabel, firstColumn, secondRow);
        grid.add(inHourSpinner, secondColumn, firstRow);
        grid.add(inMinuteSpinner, thirdColumn, firstRow);
        grid.add(outHourSpinner, secondColumn, secondRow);
        grid.add(outMinuteSpinner, thirdColumn, secondRow);

        inHourSpinner.setPadding(new Insets(insetValue));
        inMinuteSpinner.setPadding(new Insets(insetValue));
        outHourSpinner.setPadding(new Insets(insetValue));
        outMinuteSpinner.setPadding(new Insets(insetValue));

        inHourSpinner.setPrefWidth(spinnerWidth);
        inMinuteSpinner.setPrefWidth(spinnerWidth);
        outHourSpinner.setPrefWidth(spinnerWidth);
        outMinuteSpinner.setPrefWidth(spinnerWidth);

        grid.setHgap(gridHGap);
        grid.setVgap(gridVGap);

        grid.setAlignment(Pos.CENTER);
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

    private ImageView getImageView(String path){
        ImageView imageView = null;
        try{
            imageView = new ImageView(new Image(Objects.requireNonNull(getClass().getResourceAsStream(path))));
            imageView.setFitHeight(buttonImageHeight);
            imageView.setFitWidth(buttonImageWidth);

        }catch (NullPointerException e){
            System.err.println("Error while loading icon : " + e.getMessage() + " : " + e.getCause());
        }
        return imageView;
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

    public String getUuidEmployee() {
        return comboBoxForEmployeeId.getValue();
    }

    public int getInHour() {
        return inHourSpinner.getValue();
    }

    public int getInMinute() {
        return inMinuteSpinner.getValue();
    }

    public int getOutHour() {
        return outHourSpinner.getValue();
    }

    public int getOutMinute() {
        return outMinuteSpinner.getValue();
    }
}
