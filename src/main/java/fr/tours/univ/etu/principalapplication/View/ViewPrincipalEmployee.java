package fr.tours.univ.etu.principalapplication.View;

import fr.tours.univ.etu.principalapplication.Controller.ControllerEmployee;
import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.*;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.util.ArrayList;
import java.util.UUID;

/**
 * This class represents the main view for managing employees in the application.
 * It handles the display, input, filtering, and interaction components related to employee data.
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
public class ViewPrincipalEmployee {

    /**
     * Attribute representing an instance of <b><i>ControllerPrincipal</i></b>.
     * */
    ControllerPrincipal controllerPrincipal;

    /**
     * Attribute representing an instance of <b><i>ControllerEmployee</i></b>.
     * */
    private ControllerEmployee controllerEmployee;

    public static final ObservableList<Employee> masterData = FXCollections.observableArrayList();
    public static FilteredList<Employee> filteredData;
    TableView<Employee> tableView;


    TextField nameField;
    TextField surnameField;
    ComboBox<String> deptBox;

    TableColumn<Employee, UUID> uuidCol;
    TableColumn<Employee, String> nameCol;
    TableColumn<Employee, String> surnameCol;
    TableColumn<Employee, String> deptCol;
    TableColumn<Employee, Status> statusCol;
    TableColumn<Employee, String> departureCol;
    TableColumn<Employee, String> arrivalCol;
    Spinner<Integer> arrivalColHour;
    Spinner<Integer> arrivalColMinute;
    Spinner<Integer> departureColHour;
    Spinner<Integer> departureColMinute;

    private Label nameLabel;
    private Label surnameLabel;
    private Label departmentLabel;
    private Label statusLabel;
    private Label checkOutLabel;
    private Label checkInLabel;

    private Label titleLabel;
    private HBox hBoxForTitle;

    GridPane grid;
    ComboBox<Status> statusBox;


    /** Buttons **/
    Button addButton;
    Button deleteButton;
    Button updateButton;
    Button showPointingButton;
    private static Button employeeDetail;
    HBox arrivalHbox;
    HBox departureHbox;

    /** Filter by name **/
    TextField searchField;
    private HBox hBoxForHireInfoButton;
    private Button hireInfoButton;

    /** Layout principal **/
    VBox tableWithSearch;

    BorderPane mainLayout;

    private HBox hBoxForTotalEmployees;
    private Label totalEmployeeLabel;
    private Label totalEmployeeNumberLabel;
    private GridPane totalEmployeeGrid;

    private static final Stage stage = new Stage();

    private static final int mainLayoutPaddingInsets = 10;
    private static final int gridPaddingInsets = 10;
    private static final int gridHGap = 20;
    private static final int gridVGap = 10;


    private static final int firstColumn = 0;
    private static final int secondColumn = 1;


    private static final int firstRow = 0;
    private static final int secondRow = 1;
    private static final int thirdRow = 2;
    private static final int fourthRow = 3;
    private static final int fifthRow = 4;
    private static final int sixthRow = 5;
    private static final int seventhRow = 6;
    private static final int eighthRow = 7;
    private static final int ninthRow = 8;
    private static final int tenthRow = 9;
    private static final int eleventhRow = 10;


    private static final int tableWithSearchSpacing = 10;
    private static final int tableWithSearchInsets = 10;
    private static final int hBoxForTitleSpacing = 10;


    private static final int buttonsWith = 140;
    private static final int buttonsEight = 30;


    private static final int tableViewWidth = 800;


    private static final int minHour = 0;
    private static final int maxHour = 23;
    private static final int startHour = 8;
    private static final int stepHour = 1;

    private static final int minMinute = 0;
    private static final int maxMinute = 55;
    private static final int startMinute = 15;
    private static final int stepMinute = 5;


    private static final int spinnersPaddingInsets = 5;
    private static final int spinnersWidth = 75;


    /**
     * Initializes the employee view by setting up components,
     * populating data, configuring controls and layout,
     * and preparing the user interface for interaction.
     */
    public void initialize(){

        initContents();
        initAndFillTableViewColumn();
        initializeLabels();
        fillTableViewSearch();
        fillGrid();
        initData();
        fillMainLayout();
        loadDataToTableViewData();
        fillHBoxForTitle();
        fillTimeSpinner();
        fillArrivalHBox();
        fillDepartureHBox();
        setOnActionAllButton();
        fillEmployeeHBoxHireInfo();

    }

    /**
     * Add <code>hireInfoButton</code> to <code>hBoxForHireInfoButton</code>.
     * */
    private void fillEmployeeHBoxHireInfo(){
        hBoxForHireInfoButton.getChildren().add(hireInfoButton);
    }

    /**
     * Add a text to <code>totalEmployeeLabel</code>.
     * */
    public void fillTotalEmployeesLabel(String title){
        if (totalEmployeeLabel != null){
            totalEmployeeLabel.setText(title);
        }
    }

    /**
     * Set total employees in a department to <code>totalEmployeeNumberLabel</code>.
     * */
    public void fillTotalEmployeesNumberLabel(String number){
        if (totalEmployeeNumberLabel != null){
            totalEmployeeNumberLabel.setText(number);
        }
    }

    /**
     * Method used to initialize employee by department view.
     * */
    private void initTotalEmployees() {
        hBoxForTotalEmployees = new HBox();
        totalEmployeeLabel = new Label("Total Employees By Department : ");
        totalEmployeeNumberLabel = new Label();
        totalEmployeeGrid = new GridPane();

        totalEmployeeLabel.setStyle("-fx-text-fill: white;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");

        totalEmployeeNumberLabel.setStyle("-fx-text-fill: green;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");

        totalEmployeeGrid.add(totalEmployeeLabel, PrincipalViewUtil.ZERO, PrincipalViewUtil.ZERO);
        totalEmployeeGrid.add(totalEmployeeNumberLabel, PrincipalViewUtil.ONE, PrincipalViewUtil.ZERO);

        hBoxForTotalEmployees.setAlignment(Pos.CENTER);
        hBoxForTotalEmployees.getChildren().add(totalEmployeeGrid);
    }

    /**
     * Method used to initialize and fill HBox for title.
     * */
    private void fillHBoxForTitle(){
        hBoxForTitle.getChildren().add(titleLabel);
        hBoxForTitle.setSpacing(hBoxForTitleSpacing);
        hBoxForTitle.setAlignment(Pos.CENTER);
    }

    /**
     * Method used to fill labels.
     * */
    private void initializeLabels(){
        nameLabel = new Label("Name:");
        surnameLabel = new Label("Surname:");

        departmentLabel = new Label("Department:");
        statusLabel = new Label("Status:");
        checkOutLabel = new Label("Departure Time:");
        checkInLabel = new Label("Arrival Time:");

        titleLabel = new Label("MANAGE COMPANY EMPLOYEES");
        titleLabel.setStyle("-fx-text-fill: white;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");

        nameLabel.setStyle("-fx-text-fill: white");
        surnameLabel.setStyle("-fx-text-fill: white");

        departmentLabel.setStyle("-fx-text-fill: white");
        statusLabel.setStyle("-fx-text-fill: white");
        checkOutLabel.setStyle("-fx-text-fill: white");
        checkInLabel.setStyle("-fx-text-fill: white");
    }

    /**
     * Sets the action handlers for all buttons in the UI.
     * This method links each button's action to its corresponding handler method.
     */
    private void setOnActionAllButton() {
        handleAddButtonAction();
        handleDeleteAction();
        handleFilter();
        handleShowPointing();
        handleUpdateButtonAction();
        handleEmployeeDetail();
        handleHireInfo();
    }

    /**
     * Configures the main layout of the view.
     * Sets the padding and arranges the main components
     */
    private void fillMainLayout(){
        mainLayout.setPadding(new Insets(mainLayoutPaddingInsets));
        mainLayout.setCenter(tableWithSearch);
        mainLayout.setLeft(grid);
        mainLayout.setTop(hBoxForTitle);
        mainLayout.setRight(hBoxForHireInfoButton);

        BorderPane.setMargin(tableWithSearch,new Insets(25,0,0,0));
        BorderPane.setMargin(grid,new Insets(25,0,0,0));
        BorderPane.setMargin(hBoxForTitle,new Insets(25,0,0,0));

        mainLayout.setStyle("-fx-background-color: #4D3D10 #582E35 #C7B480 #ffa");
    }

    /**
     * Initializes the data for the UI components.
     * This method populates the department and status combo boxes with predefined values,
     * and adds two default employees to the master data list if they are not already present.
     */
    private void initData(){
        deptBox.getItems().addAll(PrincipalViewUtil.DI_DEPARTMENT, PrincipalViewUtil.DMS_DEPARTMENT, PrincipalViewUtil.DAE_DEPARTMENT);

        ArrayList<Department> list = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);

        if (list != null && !list.isEmpty()){
            for (Department department : list){
                if (!deptBox.getItems().contains(department.getName())){
                    deptBox.getItems().add(department.getName());
                }
            }
        }

        statusBox.getItems().addAll(Status.DG, Status.DRH, Status.SimpleEMP);

    }

    /**
     * Configures and populates the grid layout with form fields and action buttons.
     */
    private void fillGrid() {
        grid.setPadding(new Insets(gridPaddingInsets));
        grid.setHgap(gridHGap);
        grid.setVgap(gridVGap);
        grid.setAlignment(Pos.TOP_LEFT);

        addNodeToGrid(nameLabel,firstColumn,firstRow);
        addNodeToGrid(surnameLabel,firstColumn,secondRow);
        addNodeToGrid(departmentLabel,firstColumn,thirdRow);
        addNodeToGrid(statusLabel,firstColumn,fourthRow);
        addNodeToGrid(checkInLabel,firstColumn,fifthRow);
        addNodeToGrid(checkOutLabel,firstColumn,sixthRow);

        addNodeToGrid(nameField,secondColumn,firstRow);
        addNodeToGrid(surnameField,secondColumn,secondRow);
        addNodeToGrid(deptBox,secondColumn,thirdRow);
        addNodeToGrid(statusBox,secondColumn,fourthRow);
        addNodeToGrid(arrivalHbox,secondColumn,fifthRow);
        addNodeToGrid(departureHbox,secondColumn,sixthRow);

        addNodeToGridInSpecificRow(addButton,seventhRow);
        addNodeToGridInSpecificRow(deleteButton,eighthRow);
        addNodeToGridInSpecificRow(updateButton,ninthRow);
        addNodeToGridInSpecificRow(showPointingButton,tenthRow);
        addNodeToGridInSpecificRow(employeeDetail,eleventhRow);


    }

    /**
     * Add node to grid in specific column and row.
     * @param node : Node
     * @param column : int
     * @param row : int
     * */
    private void addNodeToGrid(Node node,int column,int row){
        grid.add(node,column,row);
    }

    /**
     * Add node to grid in specific row.
     * @param node : Node
     * @param row : int
     * */
    private void addNodeToGridInSpecificRow(Node node,int row){
        grid.add(node,secondColumn,row);
    }

    /**
     * Sets up the layout that contains the search field and the employee table.
     */
    private void fillTableViewSearch(){
        tableWithSearch = new VBox(tableWithSearchSpacing, searchField, tableView);

        searchField.setPromptText("Search by Name...");

        tableWithSearch.setPadding(new Insets(tableWithSearchInsets));
    }

    /**
     * Initializes all UI components used in the employee view,
     * including input fields, table columns, layout containers, and buttons.
     */
    private void initContents(){
        nameField = new TextField();
        surnameField = new TextField();
        deptBox = new ComboBox<>();

        tableView = new TableView<>();
        searchField = new TextField();
        hBoxForHireInfoButton = new HBox();
        hireInfoButton = new Button("HireInfo",PrincipalViewUtil.getImageView(PrincipalViewUtil.HIRE_ICON_IMAGE_PATH));
        hireInfoButton.setCursor(Cursor.HAND);
        hireInfoButton.setContentDisplay(ContentDisplay.TOP);
        hireInfoButton.setStyle("-fx-background-color: #AAd");

        mainLayout = new BorderPane();

        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        uuidCol = new TableColumn<>("Employee UUID");
        nameCol = new TableColumn<>("Name");
        surnameCol = new TableColumn<>("Surname");
        deptCol = new TableColumn<>("Department");
        statusCol = new TableColumn<>("Status");
        arrivalCol = new TableColumn<>("Arrival Time");
        departureCol = new TableColumn<>("Departure Time");
        arrivalColHour = new Spinner<>() ;
        arrivalColMinute = new Spinner<>() ;
        departureColHour = new Spinner<>();
        departureColMinute = new Spinner<>();
        arrivalHbox = new HBox();
        departureHbox = new HBox();
        hBoxForTitle = new HBox();

        grid = new GridPane();
        statusBox = new ComboBox<>();


        addButton = new Button("Add Employee", PrincipalViewUtil.getImageView(PrincipalViewUtil.PLUS_IMAGE_PATHS));
        deleteButton = new Button("Delete Employee", PrincipalViewUtil.getImageView(PrincipalViewUtil.DELETE_IMAGE_PATHS));
        updateButton = new Button("Update Employee", PrincipalViewUtil.getImageView(PrincipalViewUtil.UPDATE_IMAGE_PATHS));
        showPointingButton = new Button("Show Pointing", PrincipalViewUtil.getImageView(PrincipalViewUtil.SHOW_IMAGE_PATHS));
        employeeDetail = new Button("Employee Detail", PrincipalViewUtil.getImageView(PrincipalViewUtil.DETAIL_IMAGE_PATHS));

        addButton.setPrefWidth(buttonsWith);
        deleteButton.setPrefWidth(buttonsWith);
        updateButton.setPrefWidth(buttonsWith);
        showPointingButton.setPrefWidth(buttonsWith);
        employeeDetail.setPrefWidth(buttonsWith);

        addButton.setPrefHeight(buttonsEight);
        deleteButton.setPrefHeight(buttonsEight);
        updateButton.setPrefHeight(buttonsEight);
        showPointingButton.setPrefHeight(buttonsEight);
        employeeDetail.setPrefHeight(buttonsEight);

        addButton.setCursor(Cursor.HAND);
        deleteButton.setCursor(Cursor.HAND);
        updateButton.setCursor(Cursor.HAND);
        showPointingButton.setCursor(Cursor.HAND);
        employeeDetail.setCursor(Cursor.HAND);

        addButton.setContentDisplay(ContentDisplay.LEFT);
        deleteButton.setContentDisplay(ContentDisplay.LEFT);
        updateButton.setContentDisplay(ContentDisplay.LEFT);
        showPointingButton.setContentDisplay(ContentDisplay.LEFT);
        employeeDetail.setContentDisplay(ContentDisplay.LEFT);

        addButton.setAlignment(Pos.CENTER_LEFT);
        deleteButton.setAlignment(Pos.CENTER_LEFT);
        updateButton.setAlignment(Pos.CENTER_LEFT);
        showPointingButton.setAlignment(Pos.CENTER_LEFT);
        employeeDetail.setAlignment(Pos.CENTER_LEFT);

    }

    /**
     * Adds the arrival time hour and minute spinners to the arrival HBox.
     */
    private void fillArrivalHBox(){
            arrivalHbox.getChildren().addAll(arrivalColHour, arrivalColMinute);
    }

    /**
     * Adds the departure time hour and minute spinners to the departure HBox.
     */
    private void fillDepartureHBox(){
            departureHbox.getChildren().addAll(departureColHour, departureColMinute);
    }

    /**
     * Initializes and populates the table columns with employee data.
     * <p>
     * Sets the columns for employee ID, name, surname, department, status, arrival time, and departure time.
     * </p>
     */
    @SuppressWarnings("unchecked")
    private void initAndFillTableViewColumn(){
        tableView.getColumns().addAll(uuidCol,nameCol, surnameCol, deptCol, statusCol, arrivalCol, departureCol);
        tableView.setPrefWidth(tableViewWidth);

        uuidCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Employee, UUID>, ObservableValue<UUID>>() {
            @Override
            public ObservableValue<UUID> call(TableColumn.CellDataFeatures<Employee, UUID> employeeUUIDCellDataFeatures) {
                return new ObservableValueBase<UUID>() {
                    @Override
                    public UUID getValue() {
                        return employeeUUIDCellDataFeatures.getValue().getID();
                    }
                };
            }
        });

        nameCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Employee, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Employee, String> employeeStringCellDataFeatures) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return employeeStringCellDataFeatures.getValue().getName();
                    }
                };
            }
        });


        surnameCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Employee, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Employee, String> employeeStringCellDataFeatures) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return employeeStringCellDataFeatures.getValue().getSurname();
                    }
                };
            }
        });


        deptCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Employee, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Employee, String> employeeStringCellDataFeatures) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return employeeStringCellDataFeatures.getValue().getDept();
                    }
                };
            }
        });


        statusCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Employee, Status>, ObservableValue<Status>>() {
            @Override
            public ObservableValue<Status> call(TableColumn.CellDataFeatures<Employee, Status> employeeStatusCellDataFeatures) {
                return new ObservableValueBase<Status>() {
                    @Override
                    public Status getValue() {
                        return employeeStatusCellDataFeatures.getValue().getStatus();
                    }
                };
            }
        });


        arrivalCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Employee, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Employee, String> employeeStringCellDataFeatures) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return employeeStringCellDataFeatures.getValue().getArrivalTime();
                    }
                };
            }
        });


        departureCol.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Employee, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Employee, String> employeeStringCellDataFeatures) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return employeeStringCellDataFeatures.getValue().getDepartureTime();
                    }
                };
            }
        });

    }

    /**
     * Sets the controller for the main view.
     *
     * @param controllerPrincipal The controller to be set.
     */
    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    /**
     * Sets the controller for the employee view.
     *
     * @param controllerEmployee The controller to be set.
     */
    public void setControllerEmployee(ControllerEmployee controllerEmployee){
        this.controllerEmployee = controllerEmployee;
    }

    /**
     * Filters the employee table based on the search input in the search field.
     * <p>
     * Updates the displayed employees in the table as the user types in the search field.
     * </p>
     */
    public void handleFilter() {

        controllerEmployee.handleFilterEmployee();

    }

    /**
     * Handles the action when the "Show Pointing" button is clicked.
     * <p>
     * Triggers the controller to process the employee request related to the "Show Pointing" action.
     * </p>
     */
    public void handleShowPointing(){
        showPointingButton.setOnAction(e ->{

            controllerEmployee.takeEmployeeRequest("Show Pointing Button");

        });
    }

    /**
     * Handles the action when the "Delete Employee" button is clicked.
     * <p>
     * Triggers the controller to process the employee request related to the "Delete Employee" action.
     * </p>
     */
    public void handleDeleteAction(){
        deleteButton.setOnAction(e -> {

            controllerEmployee.takeEmployeeRequest("Delete Employee Button");

        });
    }

    /**
     * Handles the action when the "Employee Detail" button is clicked.
     * <p>
     * Triggers the controller to process the employee request related to the "Employee Detail" action.
     * </p>
     */
    public void handleEmployeeDetail(){

        employeeDetail.setOnAction(e->{

            controllerEmployee.takeEmployeeRequest("Employee Detail Button");

        });

    }

    /**
     * Handles the action when the "HireInfo" button is clicked.
     * <p>
     * Triggers the controller to process the employee request related to the "HireInfo" action.
     * </p>
     */
    public void handleHireInfo(){

        hireInfoButton.setOnAction(e->{
            controllerEmployee.takeEmployeeRequest("Hire Info");
        });

    }

    /**
     * Returns the currently selected employee in the table view.
     *
     * @return The selected employee, or null if no employee is selected.
     */
    public Employee getSelectedItem(){
        return tableView.getSelectionModel().getSelectedItem();
    }

    /**
     * Enables the "Employee Detail" button.
     */
    public static void setDetailAble(){
        employeeDetail.setDisable(false);
    }


    /**
     * Handles the action when the "Update Employee" button is clicked.
     * <p>
     * Triggers the controller to process the employee request related to the "Update Employee" action.
     * </p>
     */
    public void handleUpdateButtonAction(){
        updateButton.setOnAction(e -> {

            controllerEmployee.takeEmployeeRequest("Update Employee Button");

        });
    }

    /**
     * Sends a delete request with the specified UUID string to the pointing application through the controller.
     *
     * @param deleteString The UUID string representing the employee to be deleted.
     */
    public void sendDeleteUuidToPointingApplication(String deleteString){
        controllerPrincipal.sendDeleteUuidToPointingApplication(deleteString);
    }

    /**
     * Forwards the given request to the principal controller for processing.
     *
     * @param request The request to be handled by the principal controller.
     */
    public void takePrincipalEmployeeRequest(String request){
        controllerPrincipal.takePrincipalRequest(request);
    }



    /**
     * Forwards the updated employee data to the principal controller for synchronization with the pointing application.
     *
     * @param employee The employee whose updated data is to be sent to the pointing application.
     */
    public void sendUpdateEmployeeToPointingApplication(Employee employee){
        controllerPrincipal.sendUpdateEmployeeToPointingApplication(employee);
    }


    /**
     * Retrieves the name entered the name input field.
     *
     * @return The text from the name input field.
     */
    public String getNameFromTextField(){
        return nameField.getText();
    }

    /**
     * Sets the name in the name input field.
     *
     * @param name The name to set.
     */
    public void setNameTextField(String name) {
        this.nameField.setText(name);
    }

    /**
     * Retrieves the surname entered the surname input field.
     *
     * @return The text from the surname input field.
     */
    public String getSurnameFromTextField() {
        return surnameField.getText();
    }

    /**
     * Sets the surname in the surname input field.
     *
     * @param surname The surname to set.
     */
    public void setSurnameTextField(String surname) {
        this.surnameField.setText(surname);
    }

    /**
     * Retrieves the department selected in the department combo box.
     *
     * @return The selected department from the combo box.
     */
    public String getDeptFromComboBox() {
        return deptBox.getValue();
    }

    /**
     * Sets the department in the department combo box.
     *
     * @param dept The department to set.
     */
    public void setDeptComboBox(String dept) {
        this.deptBox.setValue(dept);
    }

    /**
     * Retrieves the status selected in the status combo box.
     *
     * @return The selected status from the combo box.
     */
    public Status getStatusFromComboBox() {
        return statusBox.getValue();
    }

    /**
     * Sets the status in the status combo box.
     *
     * @param status The status to set.
     */
    public void setStatusComboBox(Status status) {
        this.statusBox.setValue(status);
    }

    /**
     * Retrieves the arrival hour selected in the arrival hour spinner.
     *
     * @return The selected arrival hour.
     */
    public int getArrivalHour() {
        return arrivalColHour.getValue();
    }

    /**
     * Sets the arrival hour in the arrival hour spinner.
     *
     * @param hour The hour to set.
     */
    public void setArrivalHour(int hour) {
        this.arrivalColHour.getValueFactory().setValue(hour);
    }

    /**
     * Retrieves the arrival minute selected in the arrival minute spinner.
     *
     * @return The selected arrival minute.
     */
    public int getArrivalMinute() {
        return arrivalColMinute.getValue();
    }

    /**
     * Sets the arrival minute in the arrival minute spinner.
     *
     * @param minute The minute to set.
     */
    public void setArrivalMinute(int minute) {
        this.arrivalColMinute.getValueFactory().setValue(minute);
    }

    /**
     * Retrieves the departure hour selected in the departure hour spinner.
     *
     * @return The selected departure hour.
     */
    public int getDepartureHour() {
        return departureColHour.getValue();
    }

    /**
     * Sets the departure hour in the departure hour spinner.
     *
     * @param hour The hour to set.
     */
    public void setDepartureHour(int hour) {
        this.departureColHour.getValueFactory().setValue(hour);
    }

    /**
     * Retrieves the departure minute selected in the departure minute spinner.
     *
     * @return The selected departure minute.
     */
    public int getDepartureMinute() {
        return departureColMinute.getValue();
    }

    /**
     * Sets the departure minute in the departure minute spinner.
     *
     * @param minute The minute to set.
     */
    public void setDepartureMinute(int minute) {
        this.departureColMinute.getValueFactory().setValue(minute);
    }


    /**
     * Handles the action of the "Add Employee" button.
     * When clicked, it triggers a request to the controller to add an employee.
     */
    public void handleAddButtonAction(){
        addButton.setOnAction(e -> {

            controllerEmployee.takeEmployeeRequest("Add Employee Button");

        });
    }

    /**
     * Sends the UUID of a new employee to the pointing application.
     *
     * @param employeeUuid the UUID of the new employee
     */
    public void sendNewEmployeeToPointing(String employeeUuid) {
        controllerPrincipal.sendNewEmployeeToPointing(employeeUuid);
    }

    /**
     * Takes an issue request and forwards it to the principal controller.
     *
     * @param typeIssue the type of issue
     * @param employee the employee related to the issue
     */
    public void takeIssueRequest(TypeIssue typeIssue, Employee employee) {
        controllerPrincipal.takeIssueRequest(typeIssue, employee);
    }

    /**
     * Sets the data to be displayed in the table view.
     */
    public void setItemsToTableView() {
        tableView.setItems(masterData);
    }

    /**
     * Displays the employee view by setting the main layout in the center pane.
     */
    public void showEmployeeView() {
        PrincipalViewUtil.setCenterBorderPane(mainLayout);
    }

    /**
     * Clears the input fields for name, surname, department, and status.
     */
    public void clearFields() {
        nameField.clear();
        surnameField.clear();
        deptBox.getSelectionModel().clearSelection();
        statusBox.getSelectionModel().clearSelection();
        initSpinners();
    }

    /**
     * Initializes the spinner controls for arrival and departure time.
     */
    private void initSpinners() {
        arrivalColHour.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(minHour, maxHour, startHour, stepHour));
        arrivalColMinute.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(minMinute, maxMinute, startMinute, stepMinute));
        departureColHour.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(minHour, maxHour, startHour, stepHour));
        departureColMinute.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(minMinute, maxMinute, startMinute, stepMinute));
    }

    /**
     * Loads employee data into the table view from the serialized data.
     */
    private void loadDataToTableViewData() {
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        if (list != null && !list.isEmpty()) {
            for (Employee employee : list) {
                if (!masterData.contains(employee)) {
                    masterData.add(employee);
                }
            }
            tableView.setItems(masterData);
        }
    }


    /**
     * Sends the list of updated UUIDs to the pointing application.
     *
     * @param list the list of updated UUIDs
     */
    public void sendUpdateToPointingApplication(ArrayList<String> list) {
        controllerPrincipal.sendUpdateUuidToPointingApplication(list);
    }

    /**
     * Disables or enables the table view based on the provided boolean value.
     *
     * @param bool true to disable, false to enable
     */
    public void setDisableTableView(boolean bool) {
        tableView.setDisable(bool);
    }

    /**
     * Disables or enables all buttons except for the update button.
     *
     * @param bool true to disable, false to enable
     */
    public void setDisableButtonsExceptUpdateButton(boolean bool) {
        deleteButton.setDisable(bool);
        addButton.setDisable(bool);
        showPointingButton.setDisable(bool);
        employeeDetail.setDisable(bool);
    }

    /**
     * Fills and adjusts the time-related spinner controls.
     */
    private void fillTimeSpinner() {
        initSpinners();
        arrivalColHour.setPadding(new Insets(spinnersPaddingInsets));
        arrivalColMinute.setPadding(new Insets(spinnersPaddingInsets));
        departureColHour.setPadding(new Insets(spinnersPaddingInsets));
        departureColMinute.setPadding(new Insets(spinnersPaddingInsets));
        arrivalColHour.setPrefWidth(spinnersWidth);
        arrivalColMinute.setPrefWidth(spinnersWidth);
        departureColHour.setPrefWidth(spinnersWidth);
        departureColMinute.setPrefWidth(spinnersWidth);
    }

    /**
     * Filters the employees based on the department name and displays the results in the table view.
     *
     * @param name the department name to filter by
     */
    public void filterEmployeeByDepartmentName(String name) {

        controllerEmployee.filterEmployeeByDepartment(name);

    }


    /**
     * Initializes the content for filtering employees by department.
     */
    public void initializeFilterEmployeeByDepartmentName() {
        initContents();
        initAndFillTableViewColumn();
        initTotalEmployees();
        initializeLabels();
        fillTableViewSearch();
        fillGrid();
        fillMainLayout();
        fillTimeSpinner();
        fillArrivalHBox();
        fillDepartureHBox();
        addItemToMainLayout();
        setVisibleAllContentExceptEmployeeTableView(false);
    }

    private void addItemToMainLayout(){
        mainLayout.setTop(hBoxForTotalEmployees);
    }

    /**
     * Displays the table view of filtered employees by department name.
     */
    public void showFilterEmployeeTableView() {
        Scene scene = new Scene(mainLayout);
        stage.setScene(scene);
        stage.setTitle("Filter Employee Table By Department Name");
        PrincipalViewUtil.addIcon(stage, PrincipalViewUtil.ICON_IMAGE_PATH);
        stage.show();
    }

    /**
     * Sets visibility for all content except the employee table view.
     *
     * @param boll true to hide, false to show
     */
    private void setVisibleAllContentExceptEmployeeTableView(boolean boll) {
        grid.setVisible(boll);
        searchField.setVisible(boll);
        mainLayout.setLeft(null);
        mainLayout.setRight(null);
    }

    /**
     * Selects the specified employee in the table view.
     *
     * @param employee the employee to select
     */
    public void setItemSelected(Employee employee) {
        tableView.getSelectionModel().select(employee);
    }

    /**
     * Fires the update button action programmatically.
     */
    public void fireHandleUpDate() {
        updateButton.fire();
    }

    /**
     * Disables the employee detail button.
     *
     * @param b true to disable, false to enable
     */
    public void setEmployeeDetailButtonDisable(boolean b) {
        employeeDetail.setDisable(b);
    }

    /**
     * Clears the selection in the employee table view.
     */
    public void clearSelectionTableView() {
        tableView.getSelectionModel().clearSelection();
    }

    /**
     * Getter for search textField.
     * @return <code>searchField</code> : TextField
     * */
    public TextField getSearchField() {
        return searchField;
    }

    /**
     * Fill tableView with filtered list.
     * @param filteredData : FilteredList
     * */
    public void setFilteredListToTableView(FilteredList<Employee> filteredData) {
        tableView.setItems(filteredData);
    }

    /**
     * Fill tableView with observableList.
     * @param observableList : ObservableList
     * */
    public void setObservableListToTableView(ObservableList<Employee> observableList) {
        tableView.setItems(observableList);
    }
};