package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut.CheckInOutFirstModel;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.ObservableList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;


import java.util.UUID;

public class ViewCheckInOutVersionOne {

    private ControllerPrincipal controllerPrincipal;

    private VBox vbox;
    private HBox hBoxTitle;
    private HBox hBoxTableView;
    private HBox hBoxButtons;
    private HBox hBoxFilter;

    private TextField filterTextField;
    private Button filterButton;

    private Label titleLabel;
    private TableView<CheckInOutFirstModel> tableView;

    private TableColumn<CheckInOutFirstModel, UUID> employeeId;
    private TableColumn<CheckInOutFirstModel, String> employeeFullName;
    private TableColumn<CheckInOutFirstModel, String> checkInOutDay;
    private TableColumn<CheckInOutFirstModel, String> checkIn;
    private TableColumn<CheckInOutFirstModel, String> checkOut;

    private Button exportButton;
    private Button resetButton;
    private Button importButton;

    private static final Stage stage = new Stage();


    public void initialize(){
        initContents();
        fillHBoxTitle();
        fillHBoxButtons();
        fillHBoxFilter();
        fillHBoxTableView();
        initTableViewAndTableColumns();
        fillVBox();
        initialValueInTableView();
        handleFilteredCheckInOutVersionOneTableView();
        unHideFilterTextField(false);
        loadCheckInOut();
    }

    private void initContents(){
        vbox = new VBox();
        hBoxTitle = new HBox();
        hBoxTableView = new HBox();
        hBoxButtons = new HBox();
        hBoxFilter = new HBox();
        titleLabel = new Label("MANAGE CHECK IN OUT");
        filterTextField = new TextField();
        tableView = new TableView<>();
        employeeId = new TableColumn<>("EMPLOYEE UUID");
        employeeFullName = new TableColumn<>("FULL NAME");
        checkInOutDay = new TableColumn<>("DAY");
        checkIn = new TableColumn<>("CHECK IN");
        checkOut = new TableColumn<>("CHECK OUT");
        initButtons();
        setOnActionButtons();
    }

    private void initialValueInTableView(){
        tableView.setItems(ControllerPrincipal.checkInOutObservableList);
    }



    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    private void fillHBoxTitle(){
        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);
    }

    private void fillHBoxTableView(){
        hBoxTableView.getChildren().add(tableView);
        hBoxTableView.setAlignment(Pos.CENTER);
        hBoxTableView.setSpacing(10);
    }

    private void fillHBoxButtons(){
        hBoxButtons.getChildren().addAll(
                exportButton,
                resetButton,
                importButton
        );
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.setSpacing(200);
    }

    private void fillHBoxFilter(){
        hBoxFilter.getChildren().addAll(
                filterTextField,
                filterButton
        );
        filterButton.setCursor(Cursor.HAND);
        filterTextField.setPromptText("Filter");
        hBoxFilter.setAlignment(Pos.TOP_LEFT);
        hBoxFilter.setSpacing(10);
        hBoxFilter.setPadding(new Insets(5,5,5,150));
    }

    private void initButtons(){

        exportButton = new Button("Export",PrincipalUtil.getImageView(PrincipalUtil.EXPORT_IMAGE_PATHS));
        resetButton = new Button("Reset",PrincipalUtil.getImageView(PrincipalUtil.RESET_IMAGE_PATHS));
        importButton = new Button("Import",PrincipalUtil.getImageView(PrincipalUtil.IMPORT_IMAGE_PATHS));

        filterButton = new Button("",PrincipalUtil.getImageView(PrincipalUtil.SEARCH_IMAGE_PATHS));
        filterButton.setStyle("-fx-background-color: transparent;");



        exportButton.setCursor(Cursor.HAND);
        resetButton.setCursor(Cursor.HAND);
        importButton.setCursor(Cursor.HAND);

        exportButton.setContentDisplay(ContentDisplay.LEFT);
        resetButton.setContentDisplay(ContentDisplay.LEFT);
        importButton.setContentDisplay(ContentDisplay.LEFT);

        exportButton.setPrefWidth(90);
        resetButton.setPrefWidth(90);
        importButton.setPrefWidth(90);
    }

    private void setOnActionButtons(){
        exportButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Export");
        });
        resetButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Reset");
        });
        importButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Import");
        });
        filterButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Filter Button");
        });

    }

    public void unHideFilterTextField(boolean bool){
        filterTextField.setVisible(bool);
        filterTextField.clear();
    }

    private void handleFilteredCheckInOutVersionOneTableView(){

        controllerPrincipal.handleFilterCheckInOutVersionOne();

    }

    public TextField getFilterTextField(){
        return filterTextField;
    }

    public ObservableList<CheckInOutFirstModel> getTableViewItem(){
        return tableView.getItems();
    }

    @SuppressWarnings("unchecked")
    private void initTableViewAndTableColumns(){
        tableView.getColumns().addAll(
                employeeId,
                employeeFullName,
                checkInOutDay,
                checkIn,
                checkOut
        );
        tableView.setPrefWidth(900);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        employeeId.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, UUID>, ObservableValue<UUID>>() {
            @Override
            public ObservableValue<UUID> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, UUID> param) {
                return new ObservableValueBase<UUID>() {
                    @Override
                    public UUID getValue() {
                        return param.getValue().getEmployeeId();
                    }
                };
            }
        });

        employeeFullName.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getEmployeeFullName();
                    }
                };
            }
        });

        checkInOutDay.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getDayPointing();
                    }
                };
            }
        });

        checkIn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getCheckIn();
                    }
                };
            }
        });

        checkOut.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getCheckOut();
                    }
                };
            }
        });

    }

    private void fillVBox(){
        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxFilter,
                hBoxTableView,
                hBoxButtons
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(10);
    }

    public void showCheckInOut(){
        PrincipalUtil.setCenterVBox(vbox);
    }

    private void loadCheckInOut(){
        controllerPrincipal.loadFirstVersionCheckInOut();
        tableView.setItems(ControllerPrincipal.checkInOutObservableList);

    }

    public void filteredByEmployeeUUID(UUID uuid){

        tableView.setItems(controllerPrincipal.filterFirstVersionCheckInOutTableViewByUUID(uuid));

        showFilterByEmployeeUUIDView();
    }

    public void initializeFilterByEmployeeUUID(){
        initContents();
        fillHBoxTitle();
        fillHBoxButtons();
        fillHBoxTableView();
        initTableViewAndTableColumns();
        fillVBox();
        initialValueInTableView();
        setVisibleAllContentExceptTableView(false);
    }

    private void showFilterByEmployeeUUIDView() {
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Filter Check In Out By Employee UUID");
        stage.show();
    }

    private void setVisibleAllContentExceptTableView(boolean boll) {
        titleLabel.setVisible(boll);
        exportButton.setVisible(boll);
        resetButton.setVisible(boll);
        importButton.setVisible(boll);
    }


    public void bindSortedListWhitTableView(SortedList<CheckInOutFirstModel> checkInOutFirstModelSortedList) {
        checkInOutFirstModelSortedList.comparatorProperty().bind(tableView.comparatorProperty());
        tableView.setItems(checkInOutFirstModelSortedList);
    }

    public void clearSelectionTableView() {
        tableView.getSelectionModel().clearSelection();
    }

    public TableView<CheckInOutFirstModel> getTableView() {
        return tableView;
    }
}
