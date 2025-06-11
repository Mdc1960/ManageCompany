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

/**
 * ViewAllDeletedEmployee class representing an archive view for all deleted employee in our company.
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
public class ViewAllDeletedEmployee implements Initializable {

    /**
     * An instance of ControllerAllDeletedEmployee.
     * */
    private ControllerAllDeletedEmployee controllerAllDeletedEmployee;


    /**
     * All contents of ViewAllDeletedEmployee.
     * */
    @FXML
    private Button close;

    @FXML
    private TextField filter;

    @FXML
    private TableView<DeletedEmployees> tableView;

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


    /**
     * Method used to close ViewAllDeletedEmployee interface.
     * */
    @FXML
    void handleClose() {
        controllerAllDeletedEmployee.takeAllDeletedEmployeeRequest("Close");
    }

    public TextField getFilter(){return filter;}


    /**
     * Method called when <i>ViewAllDeletedEmployee</i> start to initialize the view.
     * @param url : URL to find ViewAllDeletedEmployee fxml file
     * @param resourceBundle : ResourceBundle
     * */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        focusContents(false);
        initColumn();
        Platform.runLater(this::loadAllDeletedEmployee);
        Platform.runLater(this::handleFilter);
        System.out.println("View all deleted employee");
    }

    /**
     * Set focusTraversable to some contents.
     * @param b : boolean
     * */
    private void focusContents(boolean b){
        filter.setFocusTraversable(b);
        tableView.setFocusTraversable(b);
        close.setFocusTraversable(b);
    }

    /**
     * Setter for controllerAllDeletedEmployee.
     * @param newControllerAllDeletedEmployee : ControllerAllDeletedEmployee
     * */
    public void setControllerAllDeletedEmployee(ControllerAllDeletedEmployee newControllerAllDeletedEmployee){
        controllerAllDeletedEmployee = newControllerAllDeletedEmployee;
    }

    /**
     * Load all deleted employee.
     * */
    private void loadAllDeletedEmployee(){
        controllerAllDeletedEmployee.loadAllDeletedEmp();
    }

    public TableView<DeletedEmployees> getTableViewDeletedEmployee(){ return tableView;}

    /**
     * Configure all tableView column.
     * */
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

    /**
     * Method used to handle filter action.
     * */
    private void handleFilter(){
        controllerAllDeletedEmployee.filterAllDeletedEmployee();
    }

}
