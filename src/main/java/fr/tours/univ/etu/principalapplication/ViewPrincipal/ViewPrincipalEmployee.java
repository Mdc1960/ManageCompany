package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut.CheckInOutFirstModel;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Status.Status;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.*;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class ViewPrincipalEmployee {

    ControllerPrincipal controllerPrincipal;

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
    Button afficherButton;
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

    }

    private void fillMainLayout(){
        mainLayout.setPadding(new Insets(10));
        mainLayout.setCenter(tableWithSearch);
        mainLayout.setLeft(grid);
    }

    private void initData(){
        deptBox.getItems().addAll(PrincipalUtil.DI_DEPARTMENT, PrincipalUtil.DMS_DEPARTMENT, PrincipalUtil.DAE_DEPARTMENT);

        statusBox.getItems().addAll(Status.DG, Status.DRH, Status.SimpleEMP);


        if (!masterData.contains(firstEmp) && !masterData.contains(secondEmp)){
            masterData.add(firstEmp);
            masterData.add(secondEmp);

        }
        tableView.setItems(masterData);

    }

    private void fillGrid(){
        grid.setPadding(new Insets(10));
        grid.setHgap(20);
        grid.setVgap(10);
        grid.setAlignment(Pos.TOP_LEFT);

        grid.add(new Label("Name:"), 0, 0); grid.add(nameField, 1, 0);
        grid.add(new Label("Surname:"), 0, 1); grid.add(surnameField, 1, 1);
        grid.add(new Label("Department:"), 0, 2); grid.add(deptBox, 1, 2);
        grid.add(new Label("Status:"), 0, 3); grid.add(statusBox, 1, 3);
        grid.add(new Label("Arrival Time:"), 0, 4); grid.add(arrivalHbox, 1, 4);
        //grid.add(arrivalColMinute, 2, 4);
        grid.add(new Label("Departure Time:"), 0, 5); grid.add(departureHbox, 1, 5);
        //grid.add(departureColMinute, 2, 5);

        grid.add(addButton, 1, 6);
        grid.add(deleteButton, 1, 7);
        grid.add(updateButton, 1, 8);
        grid.add(afficherButton, 1, 9);
        grid.add(employeeDetail, 1, 10);

    }

    private void fillTableViewSearch(){
        tableWithSearch = new VBox(10, searchField, tableView);

        searchField.setPromptText("Search by Name...");

        tableWithSearch.setPadding(new Insets(10));
    }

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
        afficherButton = new Button("Show Pointing",PrincipalUtil.getImageView(PrincipalUtil.SHOW_IMAGE_PATHS));
        employeeDetail = new Button("Employee Detail",PrincipalUtil.getImageView(PrincipalUtil.DETAIL_IMAGE_PATHS));

        addButton.setPrefWidth(140);
        deleteButton.setPrefWidth(140);
        updateButton.setPrefWidth(140);
        afficherButton.setPrefWidth(140);
        employeeDetail.setPrefWidth(140);

        addButton.setPrefHeight(30);
        deleteButton.setPrefHeight(30);
        updateButton.setPrefHeight(30);
        afficherButton.setPrefHeight(30);
        employeeDetail.setPrefHeight(30);

        addButton.setCursor(Cursor.HAND);
        deleteButton.setCursor(Cursor.HAND);
        updateButton.setCursor(Cursor.HAND);
        afficherButton.setCursor(Cursor.HAND);
        employeeDetail.setCursor(Cursor.HAND);

        addButton.setContentDisplay(ContentDisplay.LEFT);
        deleteButton.setContentDisplay(ContentDisplay.LEFT);
        updateButton.setContentDisplay(ContentDisplay.LEFT);
        afficherButton.setContentDisplay(ContentDisplay.LEFT);
        employeeDetail.setContentDisplay(ContentDisplay.LEFT);

        addButton.setAlignment(Pos.CENTER_LEFT);
        deleteButton.setAlignment(Pos.CENTER_LEFT);
        updateButton.setAlignment(Pos.CENTER_LEFT);
        afficherButton.setAlignment(Pos.CENTER_LEFT);
        employeeDetail.setAlignment(Pos.CENTER_LEFT);

    }

    private void setButtonWidth(){

    }

    private void fillArrivalHBox(){
            arrivalHbox.getChildren().addAll(arrivalColHour, arrivalColMinute);
    }
    private void fillDepartureHBox(){
            departureHbox.getChildren().addAll(departureColHour, departureColMinute);
    }

    private void initAndFillTableViewColumn(){
        tableView.getColumns().addAll(uuidCol,nameCol, surnameCol, deptCol, statusCol, arrivalCol, departureCol);
        tableView.setPrefWidth(800);

        /** TableView avec 6 colonnes **/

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

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    public void setSelectionModel(){
        /** Sélection **/
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selectedRow) -> {
            if (selectedRow != null) {
                nameField.setText(selectedRow.getName());
                surnameField.setText(selectedRow.getSurname());
                deptBox.setValue(selectedRow.getDept());
                statusBox.setValue(selectedRow.getStatus());
                //arrivalField.setText(selectedRow.getArrivalTime());
                //departureField.setText(selectedRow.getDepartureTime());
            }
        });
    }

    public void handleFilter(){
        filteredData = new FilteredList<>(masterData, p -> true);
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(emp -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                return emp.toString().toLowerCase().contains(lowerCaseFilter); // emp.get(0) = Name
            });
        });
    }

    public void handleShowPointing(){
        afficherButton.setOnAction(e ->{
            Employee selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                ViewCheckInOutVersionOne view = new ViewCheckInOutVersionOne();
                view.setControllerPrincipal(ControllerPrincipal.getInstance());
                view.initializeFilterByEmployeeUUID();
                view.filteredByEmployeeUUID(selected.getID());
                tableView.getSelectionModel().clearSelection();
            }else{
                AlertMessage.setAlert(Alert.AlertType.WARNING,"Employee Pointing Issue",null,"You have to select an employee first !!!");
            }

        });
    }

    public void handleDeleteAction(){
        deleteButton.setOnAction(e -> {
            Employee selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to delete this employee ?");

                if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK) {
                    masterData.remove(selected);
                    deleteEmployee(selected);
                    //clearFields(nameField, surnameField, deptBox, statusBox, arrivalField, departureField);

                }
                tableView.getSelectionModel().clearSelection();

            }else{
                AlertMessage.setAlert(Alert.AlertType.ERROR,"Delete Error",null,"You have to select an employee first !!!");
            }
        });
    }

    public void handleEmployeeDetail(){

        employeeDetail.setOnAction(e->{

            Employee employee = tableView.getSelectionModel().getSelectedItem();
            if (employee != null){
                PrincipalUtil.initEmployeeDetailView();
                PrincipalUtil.showEmployeeDetailView(new Stage());
                PrincipalUtil.fillTextsField(employee);
                System.out.println("Show Employee Details");
                employeeDetail.setDisable(true);
                tableView.getSelectionModel().clearSelection();
            }else{
                AlertMessage.setAlert(Alert.AlertType.WARNING,"Employee Detail Issue",null,"You have to select an employee first !!!");
            }

        });



    }

    public static void setDetailAble(){
        employeeDetail.setDisable(false);
    }

    private final AtomicInteger counter = new AtomicInteger(PrincipalUtil.ZERO);

    public void handleUpdateButtonAction(){
        updateButton.setOnAction(e -> {

            Employee selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {

                counter.incrementAndGet();
                if (counter.get() == PrincipalUtil.ONE){

                    AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to update this employee ?");

                    if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){
                        String[] arrivalTime = selected.getArrivalTime().split(":");
                        String[] departureTime = selected.getDepartureTime().split(":");
                        nameField.setText(selected.getName());
                        surnameField.setText(selected.getSurname());
                        deptBox.setValue(selected.getDept());
                        statusBox.setValue(selected.getStatus());

                        arrivalColHour.getValueFactory().setValue(Integer.parseInt(arrivalTime[0]));
                        arrivalColMinute.getValueFactory().setValue(Integer.parseInt(arrivalTime[1]));
                        departureColHour.getValueFactory().setValue(Integer.parseInt(departureTime[0]));
                        departureColMinute.getValueFactory().setValue(Integer.parseInt(departureTime[1]));

                        tableView.refresh();
                        setDisableTableView(true);
                        setDisableButtonsExceptUpdateButton(true);

                        System.out.println("Update Employee");
                    }else{
                        counter.set(PrincipalUtil.ZERO);
                        tableView.getSelectionModel().clearSelection();
                    }


                }else{
                    if (counter.get() == PrincipalUtil.TWO){

                        if (sameValueWithTextFields(selected)){
                            System.out.println("Same Value");
                           // clearFields(nameField, surnameField, deptBox, statusBox, arrivalField, departureField);
                        }else{


                            String deteleString = "Delete " + "; " + selected.getID() + " : " + selected.getName() + " " + selected.getSurname();

                            fillEmployee(selected);
                            System.out.println("New ?= " + selected);

                            saveUpdate(selected);

                            controllerPrincipal.sendDeleteUuidToPointingApplication(deteleString);

                            System.out.println("Different Value");
                           // clearFields(nameField, surnameField, deptBox, statusBox, arrivalField, departureField);
                        }
                        controllerPrincipal.takePrincipalRequest("Employee");
                        setDisableTableView(false);
                        setDisableButtonsExceptUpdateButton(false);
                        tableView.getSelectionModel().clearSelection();
                        counter.set(PrincipalUtil.ZERO);
                    }
                }


            }else{
                AlertMessage.setAlert(Alert.AlertType.ERROR,"Update Issue", null,"You have to select an employee first !!!");
            }
        });
    }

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

    public void handleAddButtonAction(){
        /** Actions des boutons **/
        addButton.setOnAction(e -> {
            if (!nameField.getText().isEmpty() && !surnameField.getText().isEmpty()) {

                if (PrincipalUtil.isWorkingTimeValid(arrivalColHour.getValue(),departureColHour.getValue())){

                    String arrivalTime = PrincipalUtil.changeIntegersToHourMinute(arrivalColHour.getValue(),arrivalColMinute.getValue());
                    String departureTime = PrincipalUtil.changeIntegersToHourMinute(departureColHour.getValue(),departureColMinute.getValue());
                    Employee newEmp = new Employee(
                            deptBox.getValue() != null ? deptBox.getValue() : "",
                            nameField.getText(),
                            surnameField.getText(),
                            statusBox.getValue(),
                            arrivalTime,
                            departureTime

                    );
                    masterData.add(newEmp);
                    tableView.setItems(masterData);

                    saveEmployee(newEmp);

                    String employeeUuid = newEmp.getID() + " : " + newEmp.getName() + " " + newEmp.getSurname();

                    controllerPrincipal.sendNewEmployeeToPointing(employeeUuid);
                    controllerPrincipal.takeIssueRequest(new TypeIssue(1),newEmp);

                    //clearFields(nameField, surnameField, deptBox, statusBox, arrivalField, departureField);

                }else{
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Work Time Error",null, "Please enter a correct Work Time !");
                }


            } else {
                AlertMessage.showAlert("Error", "Please enter the Name and Surname !");
            }
            tableView.getSelectionModel().clearSelection();
        });
    }

    public void showEmployeeView(){
        PrincipalUtil.setCenterBorderPane(mainLayout);
    }

    private void showPointageWindow() {
        Stage pointageWindow = new Stage();
        VBox pointageContent = new VBox(10);
        pointageContent.setPadding(new Insets(10));

        pointageContent.getChildren().add(new Label("Liste des Pointages des Employés"));
        pointageContent.getChildren().add(new ListView<>());

        Scene pointageScene = new Scene(pointageContent, 400, 300);
        pointageWindow.setTitle("Pointages des Employés");
        pointageWindow.setScene(pointageScene);
        pointageWindow.show();
    }

    private void clearFields(TextField name, TextField surname, ComboBox<?> dept,
                             ComboBox<?> status, TextField arrival, TextField departure) {
        name.clear();
        surname.clear();
        dept.getSelectionModel().clearSelection();
        status.getSelectionModel().clearSelection();
        arrival.clear();
        departure.clear();
    }

    private void loadDataToTableViewData(){
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (list != null && !list.isEmpty()){
            for (Employee employee : list){
                if (!masterData.contains(employee)){
                    masterData.add(employee);
                }
            }
            tableView.setItems(masterData);

        }
    }

    private void saveEmployee(Employee employee){
        DataUtil.loadAndSaveData(employee,DataUtil.EMPLOYEE_PATH);
    }

    private void deleteEmployee(Employee employee){
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (list != null && !list.isEmpty()){

            list.remove(employee);
            ArrayList<Employee> listToSerialize = new ArrayList<>(list);

            ArrayList<String> listToSend = new ArrayList<>();

            String employeeUuid = "Delete " + "; " + employee.getID() + " : " + employee.getName() + " " + employee.getSurname();

            listToSend.add(employeeUuid);

            DataUtil.serialize(listToSerialize,DataUtil.EMPLOYEE_PATH);
            controllerPrincipal.sendUpdateUuidToPointingApplication(listToSend);

        }

    }

    public void setDisableTableView(boolean bool){
        tableView.setDisable(bool);
    }

    private void setDisableButtonsExceptUpdateButton(boolean bool){
        deleteButton.setDisable(bool);
        addButton.setDisable(bool);
        afficherButton.setDisable(bool);
        employeeDetail.setDisable(bool);
    }

    private void fillTimeSpinner(){
        arrivalColHour.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0,23,8,1
        ));
        arrivalColMinute.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0,59,15, 5
        ));

        departureColHour.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0,23,8,1
        ));
        departureColMinute.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0,59,15, 5
        ));
        arrivalColHour.setPadding(new Insets(5));
        arrivalColMinute.setPadding(new Insets(5));
        departureColHour.setPadding(new Insets(5));
        departureColMinute.setPadding(new Insets((5)));

        arrivalColHour.setPrefWidth(75);
        arrivalColMinute.setPrefWidth(75);
        departureColHour.setPrefWidth(75);
        departureColMinute.setPrefWidth(75);

    }

    public void filterEmployeeByDepartmentName(String name){
        ObservableList<Employee> observableList = FXCollections.observableArrayList();
        ArrayList<Employee> listEmployee = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (listEmployee != null && !listEmployee.isEmpty()) {
            for (Employee employee : listEmployee) {
                //System.out.println(uuid + "?=? " + checkInOutFirstModel.getEmployeeId());
                if (name.equals(employee.getDept())){
                    System.out.println("OK !");
                    observableList.add(employee);
                }
            }
        }
        tableView.setItems(observableList);

        showFilterEmployeeTableView();
    }

    public void initializeFilterEmployeeByDepartmentName(){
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

    private void showFilterEmployeeTableView(){
        Scene scene = new Scene(mainLayout);
        stage.setScene(scene);
        stage.setTitle("Filter Employee Table By Department Name");
        stage.show();
    }

    private void setVisibleAllContentExceptEmployeeTableView(boolean boll){
        grid.setVisible(boll);
        searchField.setVisible(boll);
        mainLayout.setLeft(null);
    }

    public void setItemSelected(Employee employee){
        tableView.getSelectionModel().select(employee);
    }

    public void fireHandleUpDate() {
        updateButton.fire();
    }
}
