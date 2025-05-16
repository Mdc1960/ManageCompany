package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerDepartment;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewPrincipalEmployee;

public class ViewDepartment {

    private ControllerDepartment controllerDepartment;

    public static final ObservableList<Department> departmentList = FXCollections.observableArrayList();
    private final FilteredList<Department> filteredList = new FilteredList<>(departmentList, p -> true);

    TextField textid;
    TextField textname;
    TextField textResponsible;
    TextField filterField;
    TableView<Department> display;
    TableColumn<Department, Integer> idColumn;
    TableColumn<Department, String> nameColumn;
    TableColumn<Department, String> responsableColumn;
    Button btnadd;
    Button btnmod;
    Button btndel;
    Button btndisplay;

    VBox vbox;
    VBox mainVBox;
    HBox hbox;
    Region spacer;
    Stage stage;

    public void initialize() {
        /**
         * text area
         * */
        textid = new TextField();
        textid.setPromptText("ID");
        textname = new TextField();
        textname.setPromptText("Name");
        textResponsible = new TextField(); // Champ pour le responsable
        textResponsible.setPromptText("Responsible Name");

        /**
         * filter
         * */
        filterField = new TextField();
        filterField.setPromptText("search by ID, name or responsible...");
        filterField.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredList.setPredicate(dept -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return String.valueOf(dept.getIdentifier()).contains(lower)
                        || dept.getName().toLowerCase().contains(lower)
                        || dept.getNameRes().toLowerCase().contains(lower);
            });
        });
        /**
         * TableView
         * */
        display = new TableView<>();
        display.setEditable(true);

        idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> cellData.getValue().deptIdentifierProperty().asObject());
        idColumn.setPrefWidth(100);

        nameColumn = new TableColumn<>("Name Départment");
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().deptNameProperty());
        nameColumn.setPrefWidth(250);
        responsableColumn = new TableColumn<>("Name responsible");
        responsableColumn.setCellValueFactory(cellData -> cellData.getValue().nameResponsibleProperty());
        responsableColumn.setPrefWidth(200);

        display.getColumns().addAll(idColumn, nameColumn, responsableColumn);
        display.setItems(filteredList);



        /**
         * Buttons
         * */
        btnadd = new Button("Add Départment");
        btnmod = new Button("Update Départment");
        btndel = new Button("Delete Départment");
        btndisplay = new Button("Show Liste");

        /**
         * add action
         * */
        btnadd.setOnAction(e -> {
            String idText = textid.getText();
            String name = textname.getText();
            String responsible = textResponsible.getText();

            if (!idText.isEmpty() && !name.isEmpty() && !responsible.isEmpty()) {
                try {
                    int deptId = Integer.parseInt(idText);
                    boolean idExists = departmentList.stream()
                            .anyMatch(dept -> dept.getIdentifier() == deptId);
                    if (idExists) {
                        showError("this id is already used.");
                        return;
                    }

                    departmentList.add(new Department(name, deptId, responsible));
                    textid.clear();
                    textname.clear();
                    textResponsible.clear();
                } catch (NumberFormatException ex) {
                    showError("Id must to be a valide number");
                }
            } else {
                showError("please, all fields must to be full.");
            }
        });

        /**
         * modify action
         * */
        btnmod.setOnAction(e -> {
            Department selected = display.getSelectionModel().getSelectedItem();
            if (selected != null) {
                String newName = textname.getText();
                String newIdText = textid.getText();
                String newResp = textResponsible.getText();
                try {
                    int newId = Integer.parseInt(newIdText);
                    boolean idExists = departmentList.stream()
                            .anyMatch(dept -> dept.getIdentifier() == newId && dept != selected);
                    if (idExists) {
                        showError("this id is already used..");
                        return;
                    }

                    selected.setName(newName);
                    selected.setIdentifier(newId);
                    selected.setNameRes(newResp);
                    display.refresh();
                    textid.clear();
                    textname.clear();
                    textResponsible.clear();
                } catch (NumberFormatException ex) {
                    showError("Id must to be a valide number.");
                }
            } else {
                showError("please, choose the departement to modify.");
            }
        });

        /**
         * Delete action
         * */
        btndel.setOnAction(e -> {
            Department selected = display.getSelectionModel().getSelectedItem();
            if (selected != null) {
                departmentList.remove(selected);
                textid.clear();
                textname.clear();
                textResponsible.clear();
            } else {
                showError("please, choose the departement to delete.");
            }
        });

        /**
         * display action
         * */
        btndisplay.setOnAction(e -> {
            Department selected = display.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showError("Please select a department.");
            } else {
                showEmployeesInNewWindow(selected);
            }
        });

        // Sélectionner et pré-remplir les champs
        display.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                textid.setText(String.valueOf(newVal.getIdentifier()));
                textname.setText(newVal.getName());
                textResponsible.setText(newVal.getNameRes());
            }
        });

        /**
         * left layout
         * */
        vbox = new VBox(10);
        vbox.getChildren().addAll(
                new Label("ID :"), textid,
                new Label("Name :"), textname,
                new Label("Responsible :"), textResponsible,
                btnadd, btnmod, btndel, btndisplay
        );

        /**
         * main layout
         * */
        hbox = new HBox(50);
        hbox.setStyle("-fx-padding: 10;");
        //spacer = new Region();
        //HBox.setHgrow(spacer, Priority.ALWAYS);




        /**
         * main area + filter
         * */
        VBox tableZone = new VBox(10, filterField, display);

        hbox.getChildren().addAll(vbox,tableZone);

        setButtonsOnAction();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void showDepartmentView() {
        initialize();
        PrincipalUtil.setCenterHBox(hbox);
    }
    private void showEmployeesInNewWindow(Department department) {
        ViewPrincipalEmployee viewPrincipalEmployee = new ViewPrincipalEmployee();
        viewPrincipalEmployee.initializeFilterEmployeeByDepartmentName();
        viewPrincipalEmployee.filterEmployeeByDepartmentName(department.getName());
    }

    public void setControllerDepartment(ControllerDepartment controllerDepartment){
        this.controllerDepartment = controllerDepartment;
    }

    private void setButtonsOnAction(){
        btnadd.setOnAction(e->{
            controllerDepartment.takeDepartmentRequest("Add Department");
        });
        btnmod.setOnAction(e->{
            controllerDepartment.takeDepartmentRequest("Update Department");
        });
        btndel.setOnAction(e->{
            controllerDepartment.takeDepartmentRequest("Delete Department");
        });
        btndisplay.setOnAction(e->{
            controllerDepartment.takeDepartmentRequest("Show Employee List");
        });
    }

    public String getDepartmentId(){
        return textid.getText();
    }
    public String getDepartmentName(){
        return textname.getText();
    }
    public String getDepartmentResponsible(){
        return textResponsible.getText();
    }

    public void clearTextFields() {
        textid.clear();
        textname.clear();
        textResponsible.clear();
    }

    public Department getSelectedDepartment(){
        return display.getSelectionModel().getSelectedItem();
    }

}

