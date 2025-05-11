package fr.tours.univ.etu.principalapplication.ViewPrincipal;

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
    private final ObservableList<Department> departmentList = FXCollections.observableArrayList();
    private final FilteredList<Department> filteredList = new FilteredList<>(departmentList, p -> true);

    TextField textid;
    TextField textname;
    TextField filterField;
    TableView<Department> display;
    TableColumn<Department, Integer> idColumn;
    TableColumn<Department, String> nameColumn;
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

        /**
         * filter
         * */
        filterField = new TextField();
        filterField.setPromptText("search by ID or name...");
        filterField.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredList.setPredicate(dept -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return String.valueOf(dept.getIdentifier()).contains(lower) ||
                        dept.getName().toLowerCase().contains(lower);
            });
        });

        /**
         * TableView
         * */
        display = new TableView<>();
        display.setEditable(true);

        idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> cellData.getValue().deptIdentifierProperty().asObject());

        nameColumn = new TableColumn<>("Name Départment");
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().deptNameProperty());

        display.getColumns().addAll(idColumn, nameColumn);
        display.setItems(filteredList);
        idColumn.setPrefWidth(100);
        nameColumn.setPrefWidth(250);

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

            if (!idText.isEmpty() && !name.isEmpty()) {
                try {
                    int deptId = Integer.parseInt(idText);
                    boolean idExists = departmentList.stream()
                            .anyMatch(dept -> dept.getIdentifier() == deptId);
                    if (idExists) {
                        showError("this id is already used.");
                        return;
                    }

                    departmentList.add(new Department(name, deptId));
                    textid.clear();
                    textname.clear();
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
                    display.refresh();
                    textid.clear();
                    textname.clear();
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
            }
        });

        /**
         * left layout
         * */
        vbox = new VBox(10);
        vbox.getChildren().addAll(
                new Label("ID :"), textid,
                new Label("Name :"), textname,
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

        /*stage = new Stage();
        stage.setTitle("Employees in Department: " + department.getName());

        TableView<Employee> employeeTable = new TableView<>();
        ObservableList<Employee> filteredEmployees = FXCollections.observableArrayList(
                ViewPrincipalEmployee.masterData.filtered(emp -> emp.getDept().equals(department.getName()))
        );

        TableColumn<Employee, String> nameCol = new TableColumn<>("Full Name");
        nameCol.setCellValueFactory(data -> Bindings.createStringBinding(data.getValue()::toString));
        nameCol.setPrefWidth(200);

        employeeTable.setItems(filteredEmployees);
        employeeTable.getColumns().add(nameCol);

        VBox layout = new VBox(10, new Label("Employees in " + department.getName() + ":"), employeeTable);
        layout.setStyle("-fx-padding: 10;");

        Scene scene = new Scene(layout, 300, 400);
        stage.setScene(scene);
        stage.show();*/
    }
}

