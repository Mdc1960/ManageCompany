package fr.tours.univ.etu.principalapplication.View;
import fr.tours.univ.etu.principalapplication.Controller.ControllerEmployee;
import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Model.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Controller.ControllerDepartment;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import fr.tours.univ.etu.principalapplication.Model.Department.Department;

import java.util.ArrayList;


/**
 * This class represents the main view for managing Department in the application.
 * It handles the display, input, filtering, and interaction components related to department data.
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
public class ViewDepartment {

    /**
     * Attribute representing an instance of <b><i>ControllerDepartment</i></b>.
     * */
    private ControllerDepartment controllerDepartment;

    /**
     * Attribute representing an instance of <b><i>ControllerPrincipal</i></b>.
     * */
    private ControllerPrincipal controllerPrincipal;

    public static final ObservableList<Department> departmentList = FXCollections.observableArrayList();
    public static final FilteredList<Department> filteredList = new FilteredList<>(departmentList, p -> true);

    private TextField textId;
    private TextField textName;
    private ComboBox<String> comboResponsible;
    TextField filterField;
    ObservableList<String> employeeNames = FXCollections.observableArrayList();
    private TableView<Department> tableDisplay;
    TableColumn<Department, Integer> idColumn;
    TableColumn<Department, String> nameColumn;
    TableColumn<Department, String> responsibleColumn;
    private Button btnAdd;
    private Button btnMod;
    private Button btnDel;
    private Button btnDisplay;

    private Label idLabel;
    private Label nameLabel;
    private Label responsibleLabel;
    private Label titleLabel;

    private HBox hBoxForTitle;

    VBox vbox;
    HBox hbox;

    private static final int widthComboresponsible = 155;
    private static final int widthIdcolumn = 100;
    private static final int widthNamecolumn = 250;
    private static final int widthResponsiblecolumn = 200;
    private static final int widthBtn = 155;
    private static final int heightBtn = 30;
    private static final int hboxSize = 50;
    private static final int hboxTitleSize = 10;
    private static final int vboxSize = 10;
    private static final int hboxPadding = 10;
    private static final int hboxMarginv = 100;
    private static final int hboxMarginv1 = 10;
    private static final int hboxMarginv2 = 10;
    private static final int hboxMarginv3 = 10;

    /**
     * Initializes all UI components and layouts for the department view
     **/
    public void initialize() {
        initializeTextFields();
        initializeFilterField();
        initializeTableView();
        initializeLabels();
        initializeButtons();
        initializeSelectionListener();
        initializeLayouts();
        loadDepartment();
    }

    /**
     * Method used to fill labels.
     * */
    private void initializeLabels(){
        idLabel = new Label("ID :");
        nameLabel = new Label("Name :");
        responsibleLabel = new Label("Responsible :");
        titleLabel = new Label("MANAGE COMPANY DEPARTMENTS");

        titleLabel.setStyle("-fx-text-fill: white;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");

        idLabel.setStyle("-fx-text-fill: white");
        nameLabel.setStyle("-fx-text-fill: white");
        responsibleLabel.setStyle("-fx-text-fill: white");
    }

    /**
     * Initializes the text input fields (ID, Name, Responsible)
     **/
    private void initializeTextFields() {
        textId = new TextField();
        textId.setPromptText("ID");

        textName = new TextField();
        textName.setPromptText("Name");
        comboResponsible = new ComboBox<>();
        comboResponsible.setPromptText("Select Responsible");
        comboResponsible.setPrefWidth(widthComboresponsible);
        loadEmployeesFromFile();
    }

    /**
     * Initializes the search filter for department list
     **/
    private void initializeFilterField() {
        filterField = new TextField();
        filterField.setPromptText("search by ID, name or responsible...");
        controllerDepartment.filter();
    }

    /**
     * Initializes the TableView and its columns
     **/
    private void initializeTableView() {
        tableDisplay = new TableView<>();
        tableDisplay.setEditable(true);

        idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> cellData.getValue().deptIdentifierProperty().asObject());
        idColumn.setPrefWidth(widthIdcolumn);

        nameColumn = new TableColumn<>("Name Départment");
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().deptNameProperty());
        nameColumn.setPrefWidth(widthNamecolumn);

        responsibleColumn = new TableColumn<>("Name responsible");
        responsibleColumn.setCellValueFactory(cellData -> cellData.getValue().nameResponsibleProperty());
        responsibleColumn.setPrefWidth(widthResponsiblecolumn);

        tableDisplay.getColumns().add(idColumn);
        tableDisplay.getColumns().add(nameColumn);
        tableDisplay.getColumns().add(responsibleColumn);
        tableDisplay.setItems(filteredList);
    }

    /**
     * Initializes the buttons and their actions
     **/
    private void initializeButtons() {
        btnAdd = new Button("Add Départment", PrincipalViewUtil.getImageView(PrincipalViewUtil.PLUS_IMAGE_PATHS));
        btnMod = new Button("Update Départment", PrincipalViewUtil.getImageView(PrincipalViewUtil.UPDATE_IMAGE_PATHS));
        btnDel = new Button("Delete Départment", PrincipalViewUtil.getImageView(PrincipalViewUtil.DELETE_IMAGE_PATHS));
        btnDisplay = new Button("Show Employee List", PrincipalViewUtil.getImageView(PrincipalViewUtil.SHOW_IMAGE_PATHS));

        configureButtons();

        setButtonsOnAction();
    }

    /**
     * Configure buttons values.
     * */
    private void configureButtons() {
        btnAdd.setPrefWidth(widthBtn);
        btnMod.setPrefWidth(widthBtn);
        btnDel.setPrefWidth(widthBtn);
        btnDisplay.setPrefWidth(widthBtn);

        btnAdd.setPrefHeight(heightBtn);
        btnMod.setPrefHeight(heightBtn);
        btnDel.setPrefHeight(heightBtn);
        btnDisplay.setPrefHeight(heightBtn);

        btnAdd.setContentDisplay(ContentDisplay.LEFT);
        btnMod.setContentDisplay(ContentDisplay.LEFT);
        btnDel.setContentDisplay(ContentDisplay.LEFT);
        btnDisplay.setContentDisplay(ContentDisplay.LEFT);

        btnAdd.setCursor(Cursor.HAND);
        btnMod.setCursor(Cursor.HAND);
        btnDel.setCursor(Cursor.HAND);
        btnDisplay.setCursor(Cursor.HAND);

        btnAdd.setAlignment(Pos.CENTER_LEFT);
        btnMod.setAlignment(Pos.CENTER_LEFT);
        btnDel.setAlignment(Pos.CENTER_LEFT);
        btnDisplay.setAlignment(Pos.CENTER_LEFT);

    }

    /**
     * Sets listener for table row selection to update input fields
     **/
    private void initializeSelectionListener() {
        tableDisplay.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                textId.setText(String.valueOf(newVal.getIdentifier()));
                textName.setText(newVal.getName());
                comboResponsible.setValue(newVal.getNameRes());
            }
        });
    }

    /**
     * Sets up the layout with VBox and HBox containers
     **/
    private void initializeLayouts() {
        vbox = new VBox(vboxSize);
        vbox.getChildren().addAll(
                idLabel, textId,
                nameLabel, textName,
                responsibleLabel, comboResponsible,
                btnAdd, btnMod, btnDel, btnDisplay
        );
        vbox.setAlignment(Pos.CENTER);
        hBoxForTitle = new HBox(hboxTitleSize,titleLabel);
        hBoxForTitle.setAlignment(Pos.CENTER);

        VBox tableZone = new VBox(vboxSize, hBoxForTitle, filterField, tableDisplay);

        hbox = new HBox(hboxSize);
        hbox.setStyle("-fx-padding: hboxPadding;");
        hbox.getChildren().addAll(vbox, tableZone);

        hbox.setAlignment(Pos.CENTER);
        hbox.setStyle("-fx-background-color: #582E35 #C7B480 #ffa");
        HBox.setMargin(vbox, new Insets(hboxMarginv , hboxMarginv1, hboxMarginv2, hboxMarginv3));
        HBox.setMargin(tableZone, new Insets(hboxMarginv, hboxMarginv1 , hboxMarginv2, hboxMarginv3));
    }

    /**
     * Displays the department view in the main window
     **/
    public void showDepartmentView() {
        initialize();
        PrincipalViewUtil.setCenterHBox(hbox);
    }

    /**
     * Sets the department controller used for managing department operations
     * @param controllerDepartment : ControllerDepartment
     **/
    public void setControllerDepartment(ControllerDepartment controllerDepartment) {
        this.controllerDepartment = controllerDepartment;
    }

    /**
     * Attaches action listeners to the buttons (Add, Update, Delete, Display)
     **/
    private void setButtonsOnAction() {
        btnAdd.setOnAction(e -> {
            controllerDepartment.takeDepartmentRequest("Add Department");
        });
        btnMod.setOnAction(e -> {
            controllerDepartment.takeDepartmentRequest("Update Department");
        });
        btnDel.setOnAction(e -> {
            controllerDepartment.takeDepartmentRequest("Delete Department");
        });
        btnDisplay.setOnAction(e -> {
            controllerDepartment.takeDepartmentRequest("Show Employee List");
        });
    }

    /**
     * Returns the text inside the ID field
     * @return textId.getText(): String
     **/
    public String getDepartmentId() {
        return textId.getText();
    }

    /**
     * Returns the text inside the name field
     * @return textName.getText(): String
     **/
    public String getDepartmentName() {
        return textName.getText();
    }

    /**
     * Returns the text inside the responsible field
     * @return comboResponsible.getValue(): String
     **/
    public String getDepartmentResponsible() {
        return comboResponsible.getValue();
    }

    /**
     * return the filterField objet;
     * @return filterField: TextFied
     **/
    public TextField getField(){
        return filterField;
    }

    /**
     * Clears all text input fields
     **/
    public void clearTextFields() {
        textId.clear();
        textName.clear();
        comboResponsible.getSelectionModel().clearSelection();
    }

    /**
     * Returns the currently selected department from the TableView
     * @return tableDisplay.getSelectionModel().getSelectedItem(): Department
     **/
    public Department getSelectedDepartment() {
        return tableDisplay.getSelectionModel().getSelectedItem();
    }

    /**
     * Refreshes the content of the TableView
     **/
    public void displayRefresh() {
        tableDisplay.refresh();
    }

    /**
     * Public method to show employees of a given department
     * @param department : Department
     **/
    public void showEmployees(Department department) {
        showEmployeesInNewWindow(department);
    }

    /**
     * Opens a new window showing the list of employees filtered by department name
     * @param department : Department
     **/
    private void showEmployeesInNewWindow(Department department) {
        ViewPrincipalEmployee viewPrincipalEmployee = new ViewPrincipalEmployee();

        ControllerEmployee controllerEmployee = ControllerEmployee.getInstance();
        controllerEmployee.setView(viewPrincipalEmployee);

        viewPrincipalEmployee.setControllerEmployee(controllerEmployee);
        viewPrincipalEmployee.initializeFilterEmployeeByDepartmentName();
        viewPrincipalEmployee.filterEmployeeByDepartmentName(department.getName());
    }
    /**
     * Load employees from file serialized and show it in the comboResponsible
     **/
    private void loadEmployeesFromFile() {
        ArrayList<Employee> employees = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        employeeNames.clear();
        for (Employee emp : employees) {
            employeeNames.add(emp.getName() + " " + emp.getSurname());
        }
        comboResponsible.setItems(employeeNames);
    }

    /**
     * Method used to load <i>Department</i> instances into tableView.
     * */
    private void loadDepartment(){
        ArrayList<Department> departments = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);

        if (departments != null && !departments.isEmpty()){
            departments.forEach(department -> {
                if (!departmentList.contains(department)){
                    departmentList.add(department);
                }
            });

        }
        tableDisplay.setItems(departmentList);
    }

    /**
     * Setter for controllerPrincipal.
     * @param controllerPrincipal : ControllerPrincipal
     * */
    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    /**
     * Method used to take department issue.
     * @param typeIssue : TypeIssue
     * @param department : Department
     * */
    public void takeIssueRequest(TypeIssue typeIssue, Department department){
        controllerPrincipal.takeIssueRequest(typeIssue, department);
    }

    /**
     * Method used to clear tableView selectionModel.
     * */
    public void clearSelectionTableView() {
        tableDisplay.getSelectionModel().clearSelection();
    }

    /**
     * Method used to set tableView disable.
     * @param b : boolean
     * */
    public void setDisableTableView(boolean b) {
        tableDisplay.setDisable(b);
    }

    /**
     * Method used to set all buttons disable except update button.
     * @param b : boolean
     * */
    public void setDisableButtonsExceptUpdateButton(boolean b) {
        btnAdd.setDisable(b);
        btnDel.setDisable(b);
        btnDisplay.setDisable(b);
    }

    /**
     * Selects the specified department in the table view.
     *
     * @param department the department to select
     */
    public void setItemSelected(Department department) {
        tableDisplay.getSelectionModel().select(department);
    }

    /**
     * Fires the update button action programmatically.
     */
    public void fireHandleUpDate() {
        btnMod.fire();
    }


    /**
     * Method used to set filtered list to tableView.
     * @param filteredList : FilteredList
     * */
    public void setFilteredList(FilteredList<Department> filteredList) {
        tableDisplay.setItems(filteredList);
    }
}
