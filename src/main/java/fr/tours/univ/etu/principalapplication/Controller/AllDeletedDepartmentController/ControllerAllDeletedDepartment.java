package fr.tours.univ.etu.principalapplication.Controller.AllDeletedDepartmentController;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.View.AllDeletedDepartmentView.ViewAllDeletedDepartment;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

import java.util.ArrayList;

/**
 * ControllerAllDeletedDepartment class representing a controller for <i>ViewAllDeletedDepartment</i>.<br>
 * This class is a <i>Singleton</i> one.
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
public class ControllerAllDeletedDepartment {

    /**
     * An instance of ControllerAllDeletedDepartment.
     * */
    private static ControllerAllDeletedDepartment instance;

    /**
     * Request from viewAllDeletedDepartment.
     * */
    private String requestAllDeletedDepartment;

    /**
     * An instance of ViewAllDeletedDepartment.
     * */
    private ViewAllDeletedDepartment viewAllDeletedDepartment;

    /**
     * ObservableList for Department.
     * */
    public static final ObservableList<Department> observableList = FXCollections.observableArrayList();

    private ControllerAllDeletedDepartment() {}

    /**
     * Getter for instance.
     * @return <code>instance</code> : ControllerAllDeletedDepartment
     * */
    public static ControllerAllDeletedDepartment getInstance() {
        if (instance == null) {
            instance = new ControllerAllDeletedDepartment();
        }
        return instance;
    }

    /**
     * Take request form viewAllDeletedDepartment.
     * @param requestAllDeletedDepartment : String
     * */
    public void takeAllDeletedDepartmentRequest(String requestAllDeletedDepartment) {
        this.requestAllDeletedDepartment = requestAllDeletedDepartment;
        manageAllDeletedDepartmentRequest();
    }

    /**
     * Manage request from viewAllDeletedDepartment.
     * */
    private void manageAllDeletedDepartmentRequest() {
        if (requestAllDeletedDepartment.equals("Close")){
            PrincipalViewUtil.stageDeletedDepartment.close();
        }
    }

    public void setViewAllDeletedDepartment(ViewAllDeletedDepartment viewAllDeletedDepartment) {
        this.viewAllDeletedDepartment = viewAllDeletedDepartment;
    }

    /**
     * Load all deleted department.
     * */
    public void loadAllDeletedDept() {
        ArrayList<Department> listDeletedDept = DataUtil.deserialize(DataUtil.COMPANY_DELETE_DEPARTMENT);
        if(listDeletedDept != null && !listDeletedDept.isEmpty()){
            observableList.addAll(listDeletedDept);
            viewAllDeletedDepartment.getTableView().setItems(observableList);
        }
    }

    /**
     * Filter all deleted department.
     * */
    public void filterAllDeletedDept() {
        FilteredList<Department> filteredList = new FilteredList<>(viewAllDeletedDepartment.getTableView().getItems());
        viewAllDeletedDepartment.getFilter().textProperty().addListener((observable , oldValue , newValue)->{
            filteredList.setPredicate(deletedDepartment -> {
                if(newValue == null || newValue.isEmpty())
                    return true;
                String lowerCaseFilter = newValue.toLowerCase();

                if (deletedDepartment.getName().toLowerCase().contains(lowerCaseFilter)){
                    return true;
                }else if (String.valueOf(deletedDepartment.getIdentifier()).toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }else {
                    return (deletedDepartment.getNameRes().toLowerCase().contains(lowerCaseFilter));
                }
            });
            SortedList<Department> sortedList = new SortedList<>(filteredList);
            sortedList.comparatorProperty().bind(viewAllDeletedDepartment.getTableView().comparatorProperty());
            viewAllDeletedDepartment.getTableView().setItems(sortedList);

        });
    }
}
