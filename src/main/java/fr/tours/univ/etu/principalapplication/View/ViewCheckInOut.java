package fr.tours.univ.etu.principalapplication.View;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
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

/**
 * ViewCheckInOut class representing a view for employee <b><i>Check In/Out</i></b> sent by<br>
 * by <i>Pointing Application</i>. This class display employee pointing into a tableView.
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
public class ViewCheckInOut {

    /**
     * Attribute representing an instance of <b><i>ControllerPrincipal</i></b>.
     * */
    private ControllerPrincipal controllerPrincipal;

    /**
     * VBox representing a root for <i>ViewCheckInOutVersionOne</i> interface.
     * */
    private VBox vbox;

    /**
     * HBox for holding the label title.
     * */
    private HBox hBoxTitle;

    /**
     * HBox for holding tableView to display employee pointing.
     * */
    private HBox hBoxTableView;

    /**
     * HBox for holding all buttons (<code>Export</code>,<code>Reset</code> and <code>Import</code>).
     * */
    private HBox hBoxButtons;

    /**
     * HBox for holding filterTextField and button.
     * */
    private HBox hBoxFilter;

    /**
     * Filter textField to filter employee pointing.
     * */
    private TextField filterTextField;

    /**
     * Filter button used to hide or make <i>filter TextField</i> visible.
     * */
    private Button filterButton;

    /**
     * Button used to display current day pointing.
     * */
    private Button dayPointingButton;

    /**
     * Label for pointing title.
     * */
    private Label titleLabel;

    /**
     * TableView to display employee pointing.
     * */
    private TableView<CheckInOutModel> tableView;

    /**
     * TableColumn for employee UUID.
     * */
    private TableColumn<CheckInOutModel, UUID> employeeId;

    /**
     * TableColumn for employee full name.
     * */
    private TableColumn<CheckInOutModel, String> employeeFullName;

    /**
     * TableColumn for check in/out date.
     * */
    private TableColumn<CheckInOutModel, String> checkInOutDay;

    /**
     * TableColumn for check in.
     * */
    private TableColumn<CheckInOutModel, String> checkIn;

    /**
     * TableColumn for check out.
     * */
    private TableColumn<CheckInOutModel, String> checkOut;

    /**
     * Button used to export employees pointing.
     * */
    private Button exportButton;

    /**
     * Button used to reset employees pointing.
     * */
    private Button resetButton;

    /**
     * Button used to import employees pointing.
     * */
    private Button importButton;

    /**
     * Button used to delete an employee's pointing.
     * */
    private Button deleteButton;

    /**
     * Static final stage to show <i>ViewCheckInOutVersionOne</i> the interface.
     * */
    private static final Stage stage = new Stage();

    /**
     * A static final <i>integer</i> representing HBoxButtons <br>
     * spacing. (<code>hBoxButtonSpacing</code>)
     * */
    private static final int hBoxButtonSpacing = 150;

    /**
     * A static final <i>integer</i> representing HBoxTableView <br>
     * spacing. (<code>hBoxTableViewSpacing</code>)
     * */
    private static final int hBoxTableViewSpacing = 10;

    /**
     * A static final <i>integer</i> representing HBoxFilter <br>
     * spacing. (<code>hBoxFilterSpacing</code>)
     * */
    private static final int hBoxFilterSpacing = 10;

    /**
     * A static final <i>integer</i> representing VBox <br>
     * spacing. (<code>vBoxSpacing</code>)
     * */
    private static final int vBoxSpacing = 10;

    /**
     * A static final <i>integer</i> representing HBoxFilter <br>
     * top padding. (<code>hBoxFilterPaddingTop</code>)
     * */
    private static final int hBoxFilterPaddingTop = 5;

    /**
     * A static final <i>integer</i> representing HBoxFilter <br>
     * right padding. (<code>hBoxFilterPaddingRight</code>)
     * */
    private static final int hBoxFilterPaddingRight = 150;

    /**
     * A static final <i>integer</i> representing HBoxFilter <br>
     * bottom padding. (<code>hBoxFilterPaddingBottom</code>)
     * */
    private static final int hBoxFilterPaddingBottom = 5;

    /**
     * A static final <i>integer</i> representing HBoxFilter <br>
     * left padding. (<code>hBoxFilterPaddingLeft</code>)
     * */
    private static final int hBoxFilterPaddingLeft = 5;

    /**
     * A static final <i>integer</i> representing Button Width (<code>buttonsWidth</code>).
     * */
    private static final int buttonsWidth = 90;

    /**
     * A static final <i>integer</i> representing TableView Width (<code>tableViewWidth</code>).
     * */
    private static final int tableViewWidth = 900;

    /**
     * A static final <i>integer</i> representing employeeId Width (<code>employeeIdWidth</code>).
     * */
    private static final int employeeIdWidth = 125;

    /**
     * Method called to initialize <b><i>ViewCheckInOutVersionOne</i></b> interface.
     * */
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

    /**
     * Method used to initialize all contents of <i>ViewCheckInOutVersionOne</i>.
     * */
    private void initContents(){
        vbox = new VBox();
        hBoxTitle = new HBox();
        hBoxTableView = new HBox();
        hBoxButtons = new HBox();
        hBoxFilter = new HBox();
        titleLabel = new Label("MANAGE EMPLOYEES CHECK IN OUT");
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

    /**
     * Fill the pointing tableView with items.
     * */
    private void initialValueInTableView(){
        tableView.setItems(ControllerPrincipal.checkInOutObservableList);
    }

    /**
     * Setter for controllerPrincipal : <b><i>ControllerPrincipal</i></b>
     * @param controllerPrincipal : ControllerPrincipal
     * */
    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    /**
     * Method used to fill HBoxTitle with titleLabel.
     * */
    private void fillHBoxTitle(){
        titleLabel.setStyle("-fx-text-fill: white;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");
        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);
    }

    /**
     * Method used to fill HBoxTableView with tableView.
     * */
    private void fillHBoxTableView(){
        hBoxTableView.getChildren().add(tableView);
        hBoxTableView.setAlignment(Pos.CENTER);
        hBoxTableView.setSpacing(hBoxTableViewSpacing);
    }

    /**
     * Method used to fill HBoxButton with buttons.
     * */
    private void fillHBoxButtons(){
        hBoxButtons.getChildren().addAll(
                exportButton,
                resetButton,
                importButton,
                deleteButton
        );
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.setSpacing(hBoxButtonSpacing);
    }

    /**
     * Method used to fill HBoxFilter with filterTextField and button.
     * */
    private void fillHBoxFilter(){
        hBoxFilter.getChildren().addAll(
                filterTextField,
                filterButton,
                dayPointingButton
        );
        filterButton.setCursor(Cursor.HAND);
        filterTextField.setPromptText("Filter");
        hBoxFilter.setAlignment(Pos.TOP_CENTER);
        hBoxFilter.setSpacing(hBoxFilterSpacing);
        hBoxFilter.setPadding(new Insets(hBoxFilterPaddingTop,hBoxFilterPaddingRight,hBoxFilterPaddingBottom,hBoxFilterPaddingLeft));
    }

    /**
     * Method used to initialize all buttons.
     * */
    private void initButtons(){

        exportButton = new Button("Export", PrincipalViewUtil.getImageView(PrincipalViewUtil.EXPORT_IMAGE_PATHS));
        resetButton = new Button("Reset", PrincipalViewUtil.getImageView(PrincipalViewUtil.RESET_IMAGE_PATHS));
        importButton = new Button("Import", PrincipalViewUtil.getImageView(PrincipalViewUtil.IMPORT_IMAGE_PATHS));
        deleteButton = new Button("Delete", PrincipalViewUtil.getImageView(PrincipalViewUtil.DELETE_IMAGE_PATHS));

        filterButton = new Button("", PrincipalViewUtil.getImageView(PrincipalViewUtil.SEARCH_IMAGE_PATHS));
        filterButton.setStyle("-fx-background-color: transparent;");

        dayPointingButton = new Button("Show to Day Pointing");
        dayPointingButton.setStyle("-fx-background-color: #546E7A;" +
                "-fx-text-fill: white");



        dayPointingButton.setCursor(Cursor.HAND);
        exportButton.setCursor(Cursor.HAND);
        resetButton.setCursor(Cursor.HAND);
        importButton.setCursor(Cursor.HAND);
        deleteButton.setCursor(Cursor.HAND);

        exportButton.setContentDisplay(ContentDisplay.LEFT);
        resetButton.setContentDisplay(ContentDisplay.LEFT);
        importButton.setContentDisplay(ContentDisplay.LEFT);
        deleteButton.setContentDisplay(ContentDisplay.LEFT);

        exportButton.setPrefWidth(buttonsWidth);
        resetButton.setPrefWidth(buttonsWidth);
        importButton.setPrefWidth(buttonsWidth);
        deleteButton.setPrefWidth(buttonsWidth);
    }

    public void changeButtonName(String name){
        dayPointingButton.setText(name);
    }

    /**
     * Method used to set on action all buttons. This method will send request to<br>
     * <b><i>ControllerPrincipal</i></b> in order to perform a related tasks.
     * */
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
        dayPointingButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Day Pointing");
        });
        deleteButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Delete Pointing");
        });
    }

    /**
     * Method used to clear the tableview selection..
     * */
    public void clearSelectedPointing(){tableView.getSelectionModel().clearSelection();}

    /**
     * Method used to hide or set visible filterTextField.
     * @return <code>tableView.getSelectionModel().getSelectedItem()</code> : <i>CheckInOutModel</i>
     * */
    public CheckInOutModel getSelectedPointing(){return tableView.getSelectionModel().getSelectedItem();}


    /**
     * Method used to hide or set visible filterTextField.
     * @param bool : <i>boolean</i>
     * */
    public void unHideFilterTextField(boolean bool){
        filterTextField.setVisible(bool);
        filterTextField.clear();
    }

    /**
     * Method used to filter employee pointing tableView.
     * */
    private void handleFilteredCheckInOutVersionOneTableView(){

        controllerPrincipal.handleFilterCheckInOutVersionOne();

    }

    /**
     * Getter for filterTextField : <code>TextField</code>
     * @return <code>filterTextField</code> : <i>TextField</i>
     * */
    public TextField getFilterTextField(){
        return filterTextField;
    }

    /**
     * Method used get all pointing tableView items.
     * @return <code>tableView.getItems()</code> : <i>ObservableList</i>
     * */
    public ObservableList<CheckInOutModel> getTableViewItem(){
        return tableView.getItems();
    }

    /**
     * Method used to fill tableView with tableColumns.
     * */
    @SuppressWarnings("unchecked")
    private void initTableViewAndTableColumns(){
        employeeId.setPrefWidth(employeeIdWidth);
        tableView.getColumns().addAll(
                employeeId,
                employeeFullName,
                checkInOutDay,
                checkIn,
                checkOut
        );
        tableView.setPrefWidth(tableViewWidth);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        employeeId.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutModel, UUID>, ObservableValue<UUID>>() {
            @Override
            public ObservableValue<UUID> call(TableColumn.CellDataFeatures<CheckInOutModel, UUID> param) {
                return new ObservableValueBase<UUID>() {
                    @Override
                    public UUID getValue() {
                        return param.getValue().getEmployeeId();
                    }
                };
            }
        });

        employeeFullName.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getEmployeeFullName();
                    }
                };
            }
        });

        checkInOutDay.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getDayPointing();
                    }
                };
            }
        });

        checkIn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getCheckIn();
                    }
                };
            }
        });

        checkOut.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getCheckOut();
                    }
                };
            }
        });

    }

    /**
     * Method used to fill VBox with others contents.
     * */
    private void fillVBox(){
        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxFilter,
                hBoxTableView,
                hBoxButtons
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(vBoxSpacing);
        vbox.setStyle("-fx-background-color: #403542 #582E35 #C7B480 #ffa");
    }

    /**
     * Method used to show <i>ViewCheckInOutVersionOne</i> interface.
     * */
    public void showCheckInOut(){
        PrincipalViewUtil.setCenterVBox(vbox);
    }

    /**
     * Load all pointing into pointing tableView.
     * */
    private void loadCheckInOut(){
        controllerPrincipal.loadFirstVersionCheckInOut();
        tableView.setItems(ControllerPrincipal.checkInOutObservableList);

    }

    /**
     * Method used to show a specific employee pointing using employee UUID.
     * @param uuid : <i>UUID</i>
     * */
    public void filteredByEmployeeUUID(UUID uuid){

        tableView.setItems(controllerPrincipal.filterFirstVersionCheckInOutTableViewByUUID(uuid));

        showFilterByEmployeeUUIDView();
    }

    /**
     * Method used to initialize filter employee pointing by UUID interface.
     * */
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

    /**
     * Method used to show a specific employee pointing interface using employee UUID.
     * */
    private void showFilterByEmployeeUUIDView() {
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Filter Check In Out By Employee UUID");
        PrincipalViewUtil.addIcon(stage, PrincipalViewUtil.ICON_IMAGE_PATH);
        stage.show();
    }

    /**
     * Method used to hide or set visible all contents except tableView.
     * @param boll : <i>boolean</i>
     * */
    private void setVisibleAllContentExceptTableView(boolean boll) {
        titleLabel.setVisible(boll);
        exportButton.setVisible(boll);
        resetButton.setVisible(boll);
        importButton.setVisible(boll);
        deleteButton.setVisible(boll);
        dayPointingButton.setVisible(boll);
    }

    /**
     * Method used to fill tableView with a filtered employee pointing.
     * @param checkInOutFirstModelSortedList : <i>SortedList</i>
     * */
    public void bindSortedListWhitTableView(SortedList<CheckInOutModel> checkInOutFirstModelSortedList) {
        checkInOutFirstModelSortedList.comparatorProperty().bind(tableView.comparatorProperty());
        tableView.setItems(checkInOutFirstModelSortedList);
    }

    /**
     * Method used to clear tableView selectionModel.
     * */
    public void clearSelectionTableView() {
        tableView.getSelectionModel().clearSelection();
    }

    /**
     * Getter for tableView.
     * @return <code>tableView</code> : <b><i>TableView</i></b>
     * */
    public TableView<CheckInOutModel> getTableView() {
        return tableView;
    }

}
