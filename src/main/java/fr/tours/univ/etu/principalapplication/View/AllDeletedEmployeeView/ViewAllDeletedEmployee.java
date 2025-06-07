package fr.tours.univ.etu.principalapplication.View.AllDeletedEmployeeView;
import fr.tours.univ.etu.principalapplication.Controller.AllDeletedEmployeeController.ControllerAllDeletedEmployee;
import fr.tours.univ.etu.principalapplication.Model.Archives.DeletedEmployees;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;
import javafx.application.Platform;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.util.Callback;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.UUID;


public class ViewAllDeletedEmployee implements Initializable {
    private ControllerAllDeletedEmployee controllerAllDeletedEmployee;


    @FXML
    private Button close;

    @FXML
    private TextField filter;

    @FXML
    private TableView<DeletedEmployees> tableVIew;

    @FXML
    private TableColumn<DeletedEmployees, String> department;


    @FXML
    private TableColumn<DeletedEmployees, String> name;

    @FXML
    private TableColumn<DeletedEmployees, Status> status;

    @FXML
    private TableColumn<DeletedEmployees, String> surname;


    @FXML
    private TableColumn<DeletedEmployees, UUID> uuid;


    @FXML
    void handleClose() {
        controllerAllDeletedEmployee.takeAllDeletedEmployeeRequest("Close");
    }

    public TextField getFilter(){return filter;}


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        focusContents(false);
        initColumn();
        Platform.runLater(this::loadAllDeletedEmployee);
        Platform.runLater(this::handleFilter);
        System.out.println("View all deleted employee");
    }

    private void focusContents(boolean b){
        filter.setFocusTraversable(b);
        tableVIew.setFocusTraversable(b);
        close.setFocusTraversable(b);
    }

    public void setControllerAllDeletedEmployee(ControllerAllDeletedEmployee newControllerAllDeletedEmployee){
        controllerAllDeletedEmployee = newControllerAllDeletedEmployee;
    }

    private void loadAllDeletedEmployee(){
        controllerAllDeletedEmployee.loadAllDeletedEmp();
    }

    public TableView<DeletedEmployees> getTableViewDeletedEmployee(){ return tableVIew;}

    private void initColumn(){
        department.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<DeletedEmployees, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<DeletedEmployees, String> deletedEmployeesStringCellDataFeatures) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return deletedEmployeesStringCellDataFeatures.getValue().getDepartment();
                    }
                };
            }
        });
        name.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<DeletedEmployees, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<DeletedEmployees, String> deletedEmployeesStringCellDataFeatures) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return deletedEmployeesStringCellDataFeatures.getValue().getNameEmp();
                    }
                };
            }
        });
        surname.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<DeletedEmployees, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<DeletedEmployees, String> deletedEmployeesStringCellDataFeatures) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return deletedEmployeesStringCellDataFeatures.getValue().getSurnameEmp();
                    }
                };
            }
        });
        status.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<DeletedEmployees, Status>, ObservableValue<Status>>() {
            @Override
            public ObservableValue<Status> call(TableColumn.CellDataFeatures<DeletedEmployees, Status> deletedEmployeesStatusCellDataFeatures) {
                return new ObservableValueBase<Status>() {
                    @Override
                    public Status getValue() {
                        return deletedEmployeesStatusCellDataFeatures.getValue().getStatus();
                    }
                };
            }
        });
        uuid.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<DeletedEmployees, UUID>, ObservableValue<UUID>>() {
            @Override
            public ObservableValue<UUID> call(TableColumn.CellDataFeatures<DeletedEmployees, UUID> deletedEmployeesUUIDCellDataFeatures) {
                return new ObservableValueBase<UUID>() {
                    @Override
                    public UUID getValue() {
                        return deletedEmployeesUUIDCellDataFeatures.getValue().getEmployeeID();
                    }
                };
            }
        });
    }
    private void handleFilter(){
        controllerAllDeletedEmployee.filterAllDeletedEmployee();
    }

}
