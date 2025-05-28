package fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView;

import fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController.ControllerCheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;

/***/
public class ViewCheckInOutIssue {
    private ControllerCheckInOutIssue controllerCheckInOutIssue;
    private Label titleLabel ;
    private TableView<CheckInOutIssue> tableViewPointingIssue;
    private TableColumn<CheckInOutIssue,String> columnUUIDFullName;
    private TableColumn<CheckInOutIssue, String> columnDate;
    private TableColumn<CheckInOutIssue, String> columnDescription;
    private Button resetButton;
    private Button deleteButton;
    private Button closeButton;
    private VBox vbox;
    private HBox hBoxTitle;
    private HBox hBoxTableView;
    private HBox hBoxButtons;
    public static final Stage stage = new Stage();

    private static final int buttonsWidth = 85;
    private static final int buttonsHeight = 25;

    private static final int tableViewWidth = 800;
    private static final int tableViewHeight = 300;

    private static final int stageWidth = 600;
    private static final int stageHeight = 450;

    private static final int vBoxSpacing = 10;
    private static final int hBoxButtonsSpacing = 50;
    private static final int hBoxTableViewSpacing = 10;

    public void setControllerCheckInOutIssue(ControllerCheckInOutIssue controllerCheckInOutIssue){
        this.controllerCheckInOutIssue = controllerCheckInOutIssue;
    }

    public void initialize(){
        initContent();
        fillHBoxTitle();
        fillHBoxButtons();

        fillHBoxTableView();
        initTableViewAndTableColumns();
        fillVBox();
        setOnActionButtons();


    }

    private void initContent(){
        vbox = new VBox();
        hBoxTitle = new HBox();
        hBoxTableView = new HBox();
        hBoxButtons = new HBox();
        titleLabel = new Label("Managment Issue Check in Out ");
        tableViewPointingIssue = new TableView<>();
        columnUUIDFullName = new TableColumn<>("Full Name");
        columnDate = new TableColumn<>("Date");
        columnDescription = new TableColumn<>("Description");
        resetButton = new Button("Reset", PrincipalUtil.getImageView(PrincipalUtil.RESET_IMAGE_PATHS));
        deleteButton = new Button("Delete",PrincipalUtil.getImageView(PrincipalUtil.DELETE_IMAGE_PATHS));
        closeButton = new Button("Close",PrincipalUtil.getImageView(PrincipalUtil.LOCK_IMAGE_PATHS));

    }

    private void fillHBoxTitle(){
        titleLabel.setStyle("-fx-text-fill: white;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");
        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);
    }

    private void fillHBoxTableView(){

        hBoxTableView.getChildren().add(tableViewPointingIssue);
        hBoxTableView.setAlignment(Pos.CENTER);
        hBoxTableView.setSpacing(hBoxTableViewSpacing);
    }

    private void fillHBoxButtons(){
        hBoxButtons.getChildren().addAll(
                deleteButton,
                resetButton,
                closeButton
        );
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.setSpacing(hBoxButtonsSpacing);
    }
    private void setButtonsWidth(double width){
        resetButton.setPrefWidth(width);
        deleteButton.setPrefWidth(width);
        closeButton.setPrefWidth(width);
    }
    private void setButtonsHeight(double height){

        resetButton.setPrefHeight(height);
        deleteButton.setPrefHeight(height);
        closeButton.setPrefHeight(height);
    }
    private void setHandCursorToButtons(){

        resetButton.setCursor(Cursor.HAND);
        deleteButton.setCursor(Cursor.HAND);
        closeButton.setCursor(Cursor.HAND);
    }
    private void setButtonsAlignments(){
        resetButton.setContentDisplay(ContentDisplay.LEFT);
        deleteButton.setContentDisplay(ContentDisplay.LEFT);
        closeButton.setContentDisplay(ContentDisplay.LEFT);

    }
    private void setContentsDisplay(){
        resetButton.setAlignment(Pos.CENTER_LEFT);
        deleteButton.setAlignment(Pos.CENTER_LEFT);
        closeButton.setAlignment(Pos.CENTER_LEFT);
    }
    private void fillVBox(){

        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxTableView,
                hBoxButtons
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(vBoxSpacing);
        vbox.setStyle("-fx-background-color: #E39495 #4D3D10 #582E35 #C7B480 #ffa");
    }

    private void initButtons(){

        deleteButton = new Button("Delete",PrincipalUtil.getImageView(PrincipalUtil.EXPORT_IMAGE_PATHS));
        resetButton = new Button("Reset",PrincipalUtil.getImageView(PrincipalUtil.RESET_IMAGE_PATHS));
        closeButton = new Button("Close",PrincipalUtil.getImageView(PrincipalUtil.IMPORT_IMAGE_PATHS));




        deleteButton.setCursor(Cursor.HAND);
        resetButton.setCursor(Cursor.HAND);
        closeButton.setCursor(Cursor.HAND);

        deleteButton.setContentDisplay(ContentDisplay.LEFT);
        resetButton.setContentDisplay(ContentDisplay.LEFT);
        closeButton.setContentDisplay(ContentDisplay.LEFT);

        deleteButton.setPrefWidth(buttonsWidth);
        resetButton.setPrefWidth(buttonsWidth);
        closeButton.setPrefWidth(buttonsWidth);
    }
    private void setOnActionButtons(){
        deleteButton.setOnAction(e -> {
            controllerCheckInOutIssue.takeCheckInOutIssuesRequest("Delete");
        });
        resetButton.setOnAction(e -> {
            controllerCheckInOutIssue.takeCheckInOutIssuesRequest("Reset");
        });
        closeButton.setOnAction(e -> {
            controllerCheckInOutIssue.takeCheckInOutIssuesRequest("Close");
        });

    }
    private void initTableViewAndTableColumns(){


        tableViewPointingIssue.getColumns().addAll(
                columnUUIDFullName,
                columnDate,
                columnDescription
        );
        tableViewPointingIssue.setPrefWidth(tableViewWidth);
        tableViewPointingIssue.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);



        columnUUIDFullName.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutIssue, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutIssue, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().toString();
                    }
                };
            }
        });

        columnDate.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutIssue, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutIssue, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getDate();
                    }
                };
            }
        });

        columnDescription.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutIssue, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutIssue, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getDescription();
                    }
                };
            }
        });

    }
    public void showViewCheckInOutIssue(){
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Check In Out Issues");
        stage.setWidth(900);
        stage.setHeight(500);
        stage.show();
    }

    public TableView<CheckInOutIssue> getTableViewPointingIssue(){
        return tableViewPointingIssue;
    }





}
