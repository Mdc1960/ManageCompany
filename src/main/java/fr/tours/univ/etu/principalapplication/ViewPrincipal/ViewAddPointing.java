package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.application.Platform;
import javafx.collections.ObservableList;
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

/**
 * ViewAddPointing class use to show a manual add pointing for specific employee.<br>
 * This class allows us to add new pointing to the pointing tableView. Example : add <br>
 * a check In or Out for an employee.
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class ViewAddPointing {

    /**
     * Attribute representing an instance of <i>ControllerPrincipal</i>.
     * {@link ControllerPrincipal}
     * */
    private ControllerPrincipal controllerPrincipal;

    /**
     * Stage in which all layout for <i>ViewAddPointing</i> will be display.
     * */
    public static final Stage stage = new Stage();

    /**
     * A root parent which contains others containers.
     * */
    private VBox vbox;

    /**
     * HBox to hold employee UUID comboBox.
     * */
    private HBox hBoxForEmployeeId;

    /**
     * HBox to hold all button (Close, Add).
     * */
    private HBox hBoxButton;

    /**
     * HBox to hold title label.
     * */
    private HBox hBoxTitle;

    /**
     * HBox to hold grid.
     * */
    private HBox hBoxGrid;

    /**
     * ComboBox containing all employee UUID and full name.
     * */
    private ComboBox<String> comboBoxForEmployeeId;

    /**
     * ComboBox containing check in or out ID. i.e : <i>IN</i> or <i>OUT</i>.
     * */
    private ComboBox<String> comboBoxInOut;

    /**
     * Check In/Out label.
     * */
    private Label inOutLabel;

    /**
     * Title label.
     * */
    private Label labelForTitle;

    /**
     * Time label to set check in/out time.
     * */
    private Label timeLabel;

    /**
     * Spinner for check in/out hour.
     * */
    private Spinner<Integer> hourSpinner;

    /**
     * Spinner for check in/out minute.
     * */
    private Spinner<Integer> minuteSpinner;

    /**
     * Grid which holds all spinners and other items.
     * */
    private GridPane grid;

    /**
     * Attribute representing an instance of <i>DatePicker</i> to choose check in/out date.
     * */
    private DatePicker datePicker;

    /**
     * Date label to set check in/out date.
     * */
    private Label dateLabel;

    /**
     * Button used to add new check in/out.
     * */
    private Button addPointingButton;

    /**
     * Button used to close the stage.
     * */
    private Button closeButton;

    /**
     * A static final <i>integer</i> representing a minimum hour for the <br>
     * hourSpinner. (<code>minHour</code>)
     * */
    private static final int minHour = 0;

    /**
     * A static final <i>integer</i> representing a maximum hour for the <br>
     * hourSpinner. (<code>maxHour</code>)
     * */
    private static final int maxHour = 23;

    /**
     * A static final <i>integer</i> representing a start hour for the <br>
     * hourSpinner. (<code>initHourValue</code>)
     * */
    private static final int initHourValue = 8;

    /**
     * A static final <i>integer</i> representing a step hour for the <br>
     * hourSpinner. (<code>stepHour</code>)
     * */
    private static final int stepHour = 1;

    /**
     * A static final <i>integer</i> representing a minimum minute for the <br>
     * minuteSpinner. (<code>minMinute</code>)
     * */
    private static final int minMinute = 0;

    /**
     * A static final <i>integer</i> representing a maximum minute for the <br>
     * minuteSpinner. (<code>maxMinute</code>)
     * */
    private static final int maxMinute = 55;

    /**
     * A static final <i>integer</i> representing a start minute for the <br>
     * minuteSpinner. (<code>initMinuteValue</code>)
     * */
    private static final int initMinuteValue = 15;

    /**
     * A static final <i>integer</i> representing a step minute for the <br>
     * minuteSpinner. (<code>stepMinute</code>)
     * */
    private static final int stepMinute = 5;

    /**
     * A static final <i>integer</i> representing first column for the <br>
     * grid. (<code>firstColumn</code>)
     * */
    private static final int firstColumn = 0;

    /**
     * A static final <i>integer</i> representing second column for the <br>
     * grid. (<code>secondColumn</code>)
     * */
    private static final int secondColumn = 1;

    /**
     * A static final <i>integer</i> representing a minimum hour the <br>
     * hourSpinner. (<code>minHour</code>)
     * */
    private static final int thirdColumn = 2;

    /**
     * A static final <i>integer</i> representing first row for the <br>
     * grid. (<code>firstRow</code>)
     * */
    private static final int firstRow = 0;

    /**
     * A static final <i>integer</i> representing second row for the <br>
     * grid. (<code>secondRow</code>)
     * */
    private static final int secondRow = 1;

    /**
     * A static final <i>integer</i> representing third row for the <br>
     * grid. (<code>thirdRow</code>)
     * */
    private static final int thirdRow = 2;

    /**
     * A static final <i>integer</i> representing an inset value for spinners (<code>insetValue</code>)
     * */
    private static final int insetValue = 5;

    /**
     * A static final <i>integer</i> representing an inset value for datePicker (<code>insetValueForDatePicker</code>)
     * */
    private static final int insetValueForDatePicker = 10;

    /**
     * A static final <i>integer</i> representing spinners width (<code>spinnerWidth</code>)
     * */
    private static final int spinnerWidth = 75;

    /**
     * A static final <i>integer</i> representing a HGap for grid items (<code>gridHGap</code>)
     * */
    private static final int gridHGap = 10;

    /**
     * A static final <i>integer</i> representing a VGap for grid items (<code>gridVGap</code>)
     * */
    private static final int gridVGap = 10;

    /**
     * A static final <i>integer</i> representing a spacing between <br>
     * hBoxForEmployeeId contents. (<code>hBoxForIdSpacing</code>)
     * */
    private static final int hBoxForIdSpacing = 10;

    /**
     * A static final <i>integer</i> representing a spacing between <br>
     * hBoxTitle contents. (<code>hBoxTitleSpacing</code>)
     * */
    private static final int hBoxTitleSpacing = 10;

    /**
     * A static final <i>integer</i> representing a spacing between <br>
     * hBoxButton contents. (<code>hBoxButtonSpacing</code>)
     * */
    private static final int hBoxButtonSpacing = 50;

    /**
     * A static final <i>integer</i> representing a spacing between <br>
     * hBoxGrid contents. (<code>hBoxGridSpacing</code>)
     * */
    private static final int hBoxGridSpacing = 10;

    /**
     * A static final <i>integer</i> representing a spacing between <br>
     * vbox contents. (<code>vBoxSpacing</code>)
     * */
    private static final int vBoxSpacing = 25;

    /**
     * A static final <i>integer</i> representing a button width (<code>buttonWidth</code>)
     * */
    private static final int buttonWidth = 90;

    /**
     * A static final <i>integer</i> representing a stage width (<code>stageWidth</code>)
     * */
    private static final int stageWidth = 450;

    /**
     * A static final <i>integer</i> representing a stage height (<code>stageHeight</code>)
     * */
    private static final int stageHeight = 325;

    /**
     * A static final <i>integer</i> representing a column span for a grid content (<code>columnSpan</code>)
     * */
    private static final int columnSpan = 2;

    /**
     * A static final <i>integer</i> representing a row span for a grid content (<code>rowSpan</code>)
     * */
    private static final int rowSpan = 1;


    /**
     * Method called to initialize <b><i>ViewAddPointing</i></b> interface.
     * */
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
        setEditableComboBoxForEmployeeId(true);
        addListenerToComboBoxForEmployeeId();
    }

    /**
     * Method used to initialize all contents of <i>ViewAddPointing</i>.
     * */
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

    /**
     * Method used to fill spinners with initial values.
     * */
    private void fillTimeSpinner(){
        hourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                minHour,maxHour,initHourValue,stepHour
        ));
        minuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                minMinute,maxMinute,initMinuteValue, stepMinute
        ));

    }

    /**
     * Method used to fill comboBoxForEmployeeId.
     * */
    private void initComboBoxForEmployeeId(){
        fillComboBoxWithEmployee();
    }

    /**
     * Method used to fill comboBoxInOut.
     * */
    private void initComboBoxInOut(){
        String in = "IN";
        String out = "OUT";

        if (!comboBoxInOut.getItems().contains(in) && !comboBoxInOut.getItems().contains(out)){
            comboBoxInOut.getItems().addAll(in,out);
        }
        comboBoxInOut.setValue(comboBoxInOut.getItems().getFirst());
    }

    /**
     * Method used to fill grid pan with some contents.
     * */
    private void fillGridPane(){
        grid.add(timeLabel, firstColumn, firstRow);
        grid.add(hourSpinner, secondColumn, firstRow);
        grid.add(minuteSpinner, thirdColumn, firstRow);


        hourSpinner.setPadding(new Insets(insetValue));
        minuteSpinner.setPadding(new Insets(insetValue));
        datePicker.setPadding(new Insets(insetValueForDatePicker));
        datePicker.setEditable(false);


        hourSpinner.setPrefWidth(spinnerWidth);
        minuteSpinner.setPrefWidth(spinnerWidth);


        grid.setHgap(gridHGap);
        grid.setVgap(gridVGap);

        grid.setAlignment(Pos.CENTER);

        grid.add(dateLabel, firstColumn,secondRow );
        grid.add(datePicker, secondColumn, secondRow,columnSpan,rowSpan);
        grid.add(inOutLabel, firstColumn,thirdRow);
        grid.add(comboBoxInOut, secondColumn,thirdRow,columnSpan,rowSpan);

    }

    /**
     * Method used to get datePiker value.
     * */
    public LocalDate getSelectDate(){
        return datePicker.getValue();
    }

    /**
     * Method used to get comboBoxInOut value.
     * */
    public String getCheckInOutValue(){
        return comboBoxInOut.getValue();
    }

    /**
     * Method used to fill hBoxForEmployeeId with comboBoxForEmployeeId.
     * */
    private void fillHBoxForEmployeeId(){
        hBoxForEmployeeId.getChildren().add(comboBoxForEmployeeId);
        hBoxForEmployeeId.setSpacing(hBoxForIdSpacing);
        hBoxForEmployeeId.setAlignment(Pos.CENTER);
        comboBoxForEmployeeId.setCursor(Cursor.HAND);
    }

    /**
     * Method used to fill hBoxTitle.
     * */
    private void fillHBoxTitle(){
        hBoxTitle.getChildren().add(labelForTitle);
        hBoxTitle.setSpacing(hBoxTitleSpacing);
        hBoxTitle.setAlignment(Pos.CENTER);

        labelForTitle.setStyle("-fx-font-family: Elephant;" +
                "-fx-font-size: 15px");
    }

    /**
     * Method used to fill hBoxGrid.
     * */
    private void fillHBoxGrid(){
        hBoxGrid.getChildren().add(grid);
        hBoxGrid.setSpacing(hBoxGridSpacing);
        hBoxGrid.setAlignment(Pos.CENTER);
    }

    /**
     * Method used to fill hBoxButton.
     * */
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

    /**
     * Method used to fill vbox.
     * */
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

    /**
     * Setter for controllerPrincipal : <b><i>ControllerPrincipal</i></b>.
     * */
    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    /**
     * Method used to display <b><i>ViewAddPointing</i></b>.
     * */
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

    /**
     * Set on action add button. This method will send add new pointing request to <b><i>controllerPrincipal</i></b>.
     * */
    private void setOnActionAddPointingButton(){
        addPointingButton.setOnAction(event -> {
            controllerPrincipal.takeAddPointingRequest("Add Button");
        });
    }

    /**
     * Set onn action close button. This method will send close stage request to <b><i>controllerPrincipal</i></b>.
     * */
    private void setOnActionCloseButton(){
        closeButton.setOnAction(event -> {
            controllerPrincipal.takeAddPointingRequest("Close Button");
        });
    }

    /**
     * Add all employee UUID and full into comboBoxForEmployeeId.
     * */
    private void fillComboBoxWithEmployee(){

        controllerPrincipal.fillComboBoxWithEmployee();

    }

    /**
     * Add an employee UUID and full into comboBoxForEmployeeId.
     * */
    public void addEmployeeToComboBox(String employeeInfo){
        comboBoxForEmployeeId.getItems().add(employeeInfo);
    }

    /**
     * Method used to get comboBoxForEmployeeId value.
     * */
    public String getUuidEmployee() {
        return comboBoxForEmployeeId.getSelectionModel().getSelectedItem();
    }

    /**
     * Method used to get hourSpinner value.
     * */
    public int getInHour() {
        return hourSpinner.getValue();
    }

    /**
     * Method used to get minuteSpinner value.
     * */
    public int getInMinute() {
        return minuteSpinner.getValue();
    }

    private void setEditableComboBoxForEmployeeId(boolean boll){
        comboBoxForEmployeeId.setEditable(boll);
    }

    private void addListenerToComboBoxForEmployeeId(){
        controllerPrincipal.addListenerToAddPointingComboBoxForEmployeeId();
    }

    public ComboBox<String> getComboBoxForEmployeeId() {
        return comboBoxForEmployeeId;
    }

    public void showComboBoxForEmployeeId() {
        if (!comboBoxForEmployeeId.isShowing()){
            comboBoxForEmployeeId.show();
        }
    }

    public ObservableList<String> getComboBoxForEmployeeIdList(){
        return comboBoxForEmployeeId.getItems();
    }

    public void addItemsToComboBoxForEmployeeId(ObservableList<String> list){
        Platform.runLater(()->{
            if (!list.isEmpty()){
                comboBoxForEmployeeId.setItems(list);
            }
        });


    }
}
