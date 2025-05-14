package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerEmployee;
import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Status.Status;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.*;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * This class represents the main view for managing employees in the application.
 * It handles the display, input, filtering, and interaction components related to employee data.
 * @author SUPER CODEURS
 * @version 1.0
 */
public class ViewPrincipalEmployee {

    ControllerPrincipal controllerPrincipal;

    private ControllerEmployee controllerEmployee;

    public static final ObservableList<Employee> masterData = FXCollections.observableArrayList();
    FilteredList<Employee> filteredData;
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

    GridPane grid;
    ComboBox<Status> statusBox;


    /** Boutons **/
    Button addButton;
    Button deleteButton;
    Button updateButton;
    Button showPointingButton;
    private static Button employeeDetail;
    HBox arrivalHbox;
    HBox departureHbox;

    /** Filtre par nom **/
    TextField searchField;

    /** Layout principal **/
    VBox tableWithSearch;

    BorderPane mainLayout;



    private static final Stage stage = new Stage();

    private static final Employee firstEmp = new Employee("DI","Ayoub", "El Hatri", Status.DRH, "08:00", "17:00");
    private static final Employee secondEmp = new Employee("DAE", "Mohamed", "Ali", Status.SimpleEMP, "09:00", "18:00");

    /**
     * Initializes the employee view by setting up components,
     * populating data, configuring controls and layout,
     * and preparing the user interface for interaction.
     */
    public void initialize(){

        initContents();
        initAndFillTableViewColumn();
        fillTableViewSearch();
        fillGrid();
        initData();
        fillMainLayout();
        loadDataToTableViewData();
        fillTimeSpinner();
        fillArrivalHBox();
        fillDepartureHBox();
        setOnActionAllButton();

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
    }

    /**
     * Configures the main layout of the view.
     * Sets the padding and arranges the main components
     */
    private void fillMainLayout(){
        mainLayout.setPadding(new Insets(10));
        mainLayout.setCenter(tableWithSearch);
        mainLayout.setLeft(grid);
    }

    /**
     * Initializes the data for the UI components.
     * This method populates the department and status combo boxes with predefined values,
     * and adds two default employees to the master data list if they are not already present.
     */
    private void initData(){
        deptBox.getItems().addAll(PrincipalUtil.DI_DEPARTMENT, PrincipalUtil.DMS_DEPARTMENT, PrincipalUtil.DAE_DEPARTMENT);

        statusBox.getItems().addAll(Status.DG, Status.DRH, Status.SimpleEMP);


        if (!masterData.contains(firstEmp) && !masterData.contains(secondEmp)){
            masterData.add(firstEmp);
            masterData.add(secondEmp);

        }
        tableView.setItems(masterData);

    }

    /**
     * Configures and populates the grid layout with form fields and action buttons.
     */
    private void fillGrid() {
        grid.setPadding(new Insets(10));
        grid.setHgap(20);
        grid.setVgap(10);
        grid.setAlignment(Pos.TOP_LEFT);

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Surname:"), 0, 1);
        grid.add(surnameField, 1, 1);
        grid.add(new Label("Department:"), 0, 2);
        grid.add(deptBox, 1, 2);
        grid.add(new Label("Status:"), 0, 3);
        grid.add(statusBox, 1, 3);
        grid.add(new Label("Arrival Time:"), 0, 4);
        grid.add(arrivalHbox, 1, 4);
        grid.add(new Label("Departure Time:"), 0, 5);
        grid.add(departureHbox, 1, 5);

        grid.add(addButton, 1, 6);
        grid.add(deleteButton, 1, 7);
        grid.add(updateButton, 1, 8);
        grid.add(showPointingButton, 1, 9);
        grid.add(employeeDetail, 1, 10);

    }

    /**
     * Sets up the layout that contains the search field and the employee table.
     */
    private void fillTableViewSearch(){
        tableWithSearch = new VBox(10, searchField, tableView);

        searchField.setPromptText("Search by Name...");

        tableWithSearch.setPadding(new Insets(10));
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

        grid = new GridPane();
        statusBox = new ComboBox<>();


        addButton = new Button("Add Employee",PrincipalUtil.getImageView(PrincipalUtil.PLUS_IMAGE_PATHS));
        deleteButton = new Button("Delete Employee",PrincipalUtil.getImageView(PrincipalUtil.DELETE_IMAGE_PATHS));
        updateButton = new Button("Update Employee",PrincipalUtil.getImageView(PrincipalUtil.UPDATE_IMAGE_PATHS));
        showPointingButton = new Button("Show Pointing",PrincipalUtil.getImageView(PrincipalUtil.SHOW_IMAGE_PATHS));
        employeeDetail = new Button("Employee Detail",PrincipalUtil.getImageView(PrincipalUtil.DETAIL_IMAGE_PATHS));

        addButton.setPrefWidth(140);
        deleteButton.setPrefWidth(140);
        updateButton.setPrefWidth(140);
        showPointingButton.setPrefWidth(140);
        employeeDetail.setPrefWidth(140);

        addButton.setPrefHeight(30);
        deleteButton.setPrefHeight(30);
        updateButton.setPrefHeight(30);
        showPointingButton.setPrefHeight(30);
        employeeDetail.setPrefHeight(30);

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
        tableView.setPrefWidth(800);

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
        filteredData = new FilteredList<>(masterData, p -> true);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(emp -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();


                return emp.getName().toLowerCase().contains(lowerCaseFilter) ||
                        emp.getSurname().toLowerCase().contains(lowerCaseFilter);
            });
        });

        tableView.setItems(filteredData);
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
     * @param deteleString The UUID string representing the employee to be deleted.
     */
    public void sendDeleteUuidToPointingApplication(String deteleString){
        controllerPrincipal.sendDeleteUuidToPointingApplication(deteleString);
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
     * Fills the provided employee object with data from the input fields.
     *
     * @param employee The employee to be populated with values from the input fields.
     */
    private void fillEmployee(Employee employee){

        String arrivalTime = PrincipalUtil.changeIntegersToHourMinute(arrivalColHour.getValue(),arrivalColMinute.getValue());
        String departureTime = PrincipalUtil.changeIntegersToHourMinute(departureColHour.getValue(),departureColMinute.getValue());

        employee.setName(nameField.getText());
        employee.setSurname(surnameField.getText());
        employee.setDept(deptBox.getValue());
        employee.setStatus(statusBox.getValue());
        employee.setArrivalTime(arrivalTime);
        employee.setDepartureTime(departureTime);
    }

    /**
     * Updates the provided employee in the serialized employee list and sends the updated employee to the pointing application.
     *
     * @param employee The employee to be updated in the list and synchronized with the pointing application.
     */
    private void saveUpdate(Employee employee){
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        ArrayList<Employee> listToSerialize = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            for (Employee emp : list) {
                if (employee.getID().equals(emp.getID())) {
                    emp.setEmployee(employee);
                    controllerPrincipal.sendUpdateEmployeeToPointingApplication(emp);
                }

                listToSerialize.add(emp);
            }

            DataUtil.serialize(listToSerialize, DataUtil.EMPLOYEE_PATH);

        }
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
     * Compares the values of the given employee with the data currently entered the input fields.
     *
     * @param employee The employee whose data is to be compared with the input fields.
     * @return {@code true} if the employee's data matches the input fields, {@code false} otherwise.
     */
    private boolean sameValueWithTextFields(Employee employee){

        String arrivalTime = PrincipalUtil.changeIntegersToHourMinute(arrivalColHour.getValue(),arrivalColMinute.getValue());
        String departureTime = PrincipalUtil.changeIntegersToHourMinute(departureColHour.getValue(),departureColMinute.getValue());

        return  employee.getName().equals(nameField.getText()) &&
                employee.getSurname().equals(surnameField.getText()) &&
                employee.getDept().equals(deptBox.getValue()) &&
                (statusBox.getValue() != null && employee.getStatus().equals(statusBox.getValue())) &&
                employee.getArrivalTime().equals(arrivalTime) &&
                employee.getDepartureTime().equals(departureTime);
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
        /** Actions des boutons **/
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
        PrincipalUtil.setCenterBorderPane(mainLayout);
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
        arrivalColHour.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 8, 1));
        arrivalColMinute.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 15, 5));
        departureColHour.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 8, 1));
        departureColMinute.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 15, 5));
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
     * Saves the given employee data to the serialized file.
     *
     * @param employee the employee to save
     */
    private void saveEmployee(Employee employee) {
        DataUtil.loadAndSaveData(employee, DataUtil.EMPLOYEE_PATH);
    }

    /**
     * Deletes the specified employee from the list and updates the serialized data.
     *
     * @param employee the employee to delete
     */
    private void deleteEmployee(Employee employee) {
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        if (list != null && !list.isEmpty()) {
            list.remove(employee);
            ArrayList<Employee> listToSerialize = new ArrayList<>(list);
            ArrayList<String> listToSend = new ArrayList<>();
            String employeeUuid = "Delete " + "; " + employee.getID() + " : " + employee.getName() + " " + employee.getSurname();
            listToSend.add(employeeUuid);
            DataUtil.serialize(listToSerialize, DataUtil.EMPLOYEE_PATH);
            controllerPrincipal.sendUpdateUuidToPointingApplication(listToSend);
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
        arrivalColHour.setPadding(new Insets(5));
        arrivalColMinute.setPadding(new Insets(5));
        departureColHour.setPadding(new Insets(5));
        departureColMinute.setPadding(new Insets(5));
        arrivalColHour.setPrefWidth(75);
        arrivalColMinute.setPrefWidth(75);
        departureColHour.setPrefWidth(75);
        departureColMinute.setPrefWidth(75);
    }

    /**
     * Filters the employees based on the department name and displays the results in the table view.
     *
     * @param name the department name to filter by
     */
    public void filterEmployeeByDepartmentName(String name) {
        ObservableList<Employee> observableList = FXCollections.observableArrayList();
        ArrayList<Employee> listEmployee = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        if (listEmployee != null && !listEmployee.isEmpty()) {
            for (Employee employee : listEmployee) {
                if (name.equals(employee.getDept())) {
                    observableList.add(employee);
                }
            }
        }
        tableView.setItems(observableList);
        showFilterEmployeeTableView();
    }

    /**
     * Initializes the content for filtering employees by department.
     */
    public void initializeFilterEmployeeByDepartmentName() {
        initContents();
        initAndFillTableViewColumn();
        fillTableViewSearch();
        fillGrid();
        fillMainLayout();
        fillTimeSpinner();
        fillArrivalHBox();
        fillDepartureHBox();
        setVisibleAllContentExceptEmployeeTableView(false);
    }

    /**
     * Displays the table view of filtered employees by department name.
     */
    private void showFilterEmployeeTableView() {
        Scene scene = new Scene(mainLayout);
        stage.setScene(scene);
        stage.setTitle("Filter Employee Table By Department Name");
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
};