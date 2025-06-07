package fr.tours.univ.etu.principalapplication.View.AllDeletedDepartmentView;

import fr.tours.univ.etu.principalapplication.Controller.AllDeletedDepartmentController.ControllerAllDeletedDepartment;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import javafx.application.Platform;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Callback;

import java.net.URL;
import java.util.ResourceBundle;

public class ViewAllDeletedDepartment implements Initializable{

    private ControllerAllDeletedDepartment controllerAllDeletedDepartment;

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

    @FXML
    void handleClose(){
        controllerAllDeletedDepartment.takeAllDeletedDepartmentRequest("Close");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        focusContents(false);
        initColumn();
        Platform.runLater(this::loadAllDeletedDepartment);
        Platform.runLater(this::handleFilter);
        System.out.println("Initialize All Deleted Department!!!");
    }

    private void focusContents(boolean b){
        filter.setFocusTraversable(b);
        tableView.setFocusTraversable(b);
        close.setFocusTraversable(b);
    }

    public void setControllerAllDeletedDepartment(ControllerAllDeletedDepartment controllerAllDeletedDepartment) {
        this.controllerAllDeletedDepartment = controllerAllDeletedDepartment;
    }

    private void loadAllDeletedDepartment(){
        controllerAllDeletedDepartment.loadAllDeletedDept();
    }

    private void handleFilter(){
        controllerAllDeletedDepartment.filterAllDeletedDept();
    }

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
