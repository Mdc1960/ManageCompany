package fr.tours.univ.etu.principalapplication.View.AllDeletedDepartmentView;

import fr.tours.univ.etu.principalapplication.Controller.AllDeletedDepartmentController.ControllerAllDeletedDepartment;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import javafx.application.Platform;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.util.Callback;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * ViewAllDeletedDepartment class representing an archive view for all deleted department in our company.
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
public class ViewAllDeletedDepartment implements Initializable{

    /**
     * An instance of ControllerAllDeletedDepartment.
     * */
    private ControllerAllDeletedDepartment controllerAllDeletedDepartment;

    /**
     * All contents of ViewAllDeletedDepartment.
     * */
    @FXML
    private Button close;

    @FXML
    private TextField filter;

    @FXML
    private TableColumn<Department, Integer> idDeptColumn;

    @FXML
    private TableColumn<Department, String> nameDeptColumn;

    @FXML
    private TableColumn<Department, String> responsibleDeptColumn;

    @FXML
    private TableView<Department> tableView;

    /**
     * Method used to close ViewAllDeletedDepartment interface.
     * */
    @FXML
    void handleClose(){
        controllerAllDeletedDepartment.takeAllDeletedDepartmentRequest("Close");
    }

    /**
     * Method called when <i>ViewAllDeletedDepartment</i> start to initialize the view.
     * @param url : URL to find ViewAllDeletedDepartment fxml file
     * @param resourceBundle : ResourceBundle
     * */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        focusContents(false);
        initColumn();
        Platform.runLater(this::loadAllDeletedDepartment);
        Platform.runLater(this::handleFilter);
        System.out.println("Initialize All Deleted Department!!!");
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
     * Setter for controllerAllDeletedDepartment.
     * @param controllerAllDeletedDepartment : ControllerAllDeletedDepartment
     * */
    public void setControllerAllDeletedDepartment(ControllerAllDeletedDepartment controllerAllDeletedDepartment) {
        this.controllerAllDeletedDepartment = controllerAllDeletedDepartment;
    }

    /**
     * Load all deleted departments.
     * */
    private void loadAllDeletedDepartment(){
        controllerAllDeletedDepartment.loadAllDeletedDept();
    }

    /**
     * Method used to handle filter action.
     * */
    private void handleFilter(){
        controllerAllDeletedDepartment.filterAllDeletedDept();
    }

    /**
     * Configure all tableView column.
     * */
    private void initColumn(){
        idDeptColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Department, Integer>, ObservableValue<Integer>>() {
            @Override
            public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Department, Integer> param) {
                return new ObservableValueBase<Integer>() {
                    @Override
                    public Integer getValue() {
                        return param.getValue().getIdentifier();
                    }
                };
            }
        });
        nameDeptColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Department, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Department, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getName();
                    }
                };
            }
        });
        responsibleDeptColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Department, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Department, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getNameRes();
                    }
                };
            }
        });
    }

    public TableView<Department> getTableView() {
        return tableView;
    }

    public TextField getFilter() {
        return filter;
    }
}
