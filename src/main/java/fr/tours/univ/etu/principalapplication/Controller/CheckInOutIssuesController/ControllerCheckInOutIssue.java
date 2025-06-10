package fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.FileManager.FileManager;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.PointingIncident;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView.ViewCheckInOutIssue;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableView;
import javafx.util.Duration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/**
 * ControllerCheckInOutIssue class representing a controller for <i>ViewCheckInOutIssue</i>.<br>
 * This class is a <i>Singleton</i> one.
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class ControllerCheckInOutIssue {

    /**
     * Request from viewCheckInOutIssue.
     * */
    private String checkInOutIssueManageRequest;

    private ControllerCheckInOutIssue() {

    }

    /**
     * ObservableList for CheckInOutIssue.
     * */
    public static final ObservableList<CheckInOutIssue> observableCheckInOutIssueList = FXCollections.observableArrayList();


    /**
     * An instance of ControllerCheckInOutIssue.
     * <see>{@link ControllerCheckInOutIssue}</see>
     * */
    private static ControllerCheckInOutIssue instance;

    public void setViewIssue(ViewCheckInOutIssue viewIssue) {
        this.viewIssue = viewIssue;
    }

    /**
     * An instance of ViewCheckInOutIssue.
     * <see>{@link ViewCheckInOutIssue}</see>
     * */
    private ViewCheckInOutIssue viewIssue;

    /**
     * An instance of CheckInOutIssue.
     * <see>{@link CheckInOutIssue}</see>
     * */
    private static CheckInOutIssue checkInOutIssue;

    /**
     * An instance of PointingIncident.
     * <see>{@link PointingIncident}</see>
     * */
    private static PointingIncident pointingIncident;

    /**
     * An instance of CheckInOutModel.
     * <see>{@link CheckInOutModel}</see>
     * */
    private static CheckInOutModel checkInOut;



    /**
     * Take request from viewCheckInOutIssue.
     * @param incident : PointingIncident
     * @param checkInOutModel : CheckInOutModel
     * */
    public static void takeCheckInOutIssue(PointingIncident incident,CheckInOutModel checkInOutModel) {
        getInstance();
        new Thread(()->{
            pointingIncident = incident;
            checkInOut = checkInOutModel;
            managePointingIncident();
        }).start();
    }

    /**
     * Manage pointing incident when an employee check in/out early or late.
     * */
    private static void managePointingIncident() {

        if (pointingIncident != null && pointingIncident.getType() == 3) {

            Employee employee = ControllerPrincipal.findEmployeeByUUID(checkInOut.getEmployeeId());

            if (employee != null) {

                ArrayList<CheckInOutModel> check = ControllerPrincipal.getAnEmployeePointingByDate(
                        checkInOut.getEmployeeId(),
                        LocalDate.parse(checkInOut.getDayPointing(), PrincipalViewUtil.dateFormatter)
                );


                if (!check.isEmpty()) {
                    if (!check.getFirst().getCheckIn().equals("-")){

                        LocalTime empTime = LocalTime.parse(employee.getArrivalTime(), PrincipalViewUtil.timeFormatter);
                        LocalTime checkInTime = LocalTime.parse(check.getFirst().getCheckIn(), PrincipalViewUtil.timeFormatter);

                        if (checkInTime.isAfter(empTime)) {

                            pointingIncident.setMessage("This employee check in late.");


                        }else{
                            pointingIncident.setMessage("This employee check in early.");

                        }
                        checkInOutIssue = new CheckInOutIssue();
                        checkInOutIssue.setCheckInOutModel(checkInOut);
                        checkInOutIssue.setDate(checkInOut.getDayPointing() + "    &   " + check.getFirst().getCheckIn());
                        checkInOutIssue.setDescription(pointingIncident.getMessage());

                        DataUtil.loadAndSaveData(checkInOutIssue,DataUtil.CHECK_IN_OUT_ISSUES_PATH);


                    }

                    if (!check.getLast().getCheckOut().equals("-")){

                        LocalTime empTime = LocalTime.parse(employee.getDepartureTime(), PrincipalViewUtil.timeFormatter);
                        LocalTime checkOutTime = LocalTime.parse(check.getLast().getCheckOut(), PrincipalViewUtil.timeFormatter);

                        checkInOutIssue = new CheckInOutIssue();
                        checkInOutIssue.setCheckInOutModel(checkInOut);

                        if (checkOutTime.isAfter(empTime)) {
                            pointingIncident.setMessage("This employee check out late.");

                        }else{
                            if (empTime.getHour() == checkOutTime.getHour()) {
                                if (empTime.getMinute() > checkOutTime.getMinute()) {
                                    if (checkOutTime.getMinute() >= empTime.getMinute() - 5) {

                                        pointingIncident.setMessage("This employee check out early.");

                                    }
                                }
                            }

                        }
                        checkInOutIssue.setDate(checkInOut.getDayPointing() + "    &   " + check.getLast().getCheckOut());
                        checkInOutIssue.setDescription(pointingIncident.getMessage());
                        DataUtil.loadAndSaveData(checkInOutIssue,DataUtil.CHECK_IN_OUT_ISSUES_PATH);

                    }

                }

            }

        }
    }

    /**
     * Getter for instance.
     * @return <code>instance</code> : ControllerCheckInOutIssue
     * */
    public static ControllerCheckInOutIssue getInstance(){
        if(instance == null){
            instance = new ControllerCheckInOutIssue();
        }
        return instance;
    }

    /**
     * Method used to manage checkInOutManageRequest in viewCheckInOutIssue.
     * @param checkInOutIssueManageRequest : String
     * */
    public void takeCheckInOutIssuesManageRequest(String checkInOutIssueManageRequest) {
        this.checkInOutIssueManageRequest = checkInOutIssueManageRequest;
        manageRequest();
    }

    /**
     * Method called when user click on a button in viewCheckInOutIssue.
     * */
    private void manageRequest() {
        switch (checkInOutIssueManageRequest){
            case PrincipalViewUtil.DELETE_CHECK_IN_OUT_ISSUE:
                answerDelete();
                System.out.println("Delete affected");
                break;
            case PrincipalViewUtil.RESET_CHECK_IN_OUT_ISSUE:
                answerReset();
                System.out.println("Reset affected");
                break;
            case PrincipalViewUtil.CLOSE_CHECK_IN_OUT_ISSUE:
                viewIssue.closeStage();
                System.out.println("Close affected");
                break;
            default:
                break;
        }
    }

    /**
     * Method used to reset all checkInOutIssue.
     * */
    private void answerReset() {

        AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Reset CheckInOutIssue",null,"Are you sure you want to reset checkInOutIssue tableView items ?");

        if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){
            TableView<CheckInOutIssue> tableView = viewIssue.getTableViewPointingIssue();

            if (!tableView.getItems().isEmpty()){
                DataUtil.exportDataInCsvFormat(DataUtil.PATH_TO_RESET_CHECK_IN_OUT_ISSUE,tableView);

                observableCheckInOutIssueList.clear();
                FileManager.clearFile(DataUtil.CHECK_IN_OUT_ISSUES_PATH);

            }else{

                AlertMessage.setAlert(Alert.AlertType.ERROR,"Reset CheckInOutIssue",null,"You cannot reset an empty checkInOutIssueTableView");
            }
        }
        viewIssue.getTableViewPointingIssue().getSelectionModel().clearSelection();
    }

    /**
     * Method used to delete a checkInOutIssue.
     * */
    private void answerDelete() {
        CheckInOutIssue selected = viewIssue.getTableViewPointingIssue().getSelectionModel().getSelectedItem();

        if (selected != null) {

            AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Delete CheckInOutIssue",null,"Are you sure you want to delete this checkInOutIssue ?");

            if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){

                observableCheckInOutIssueList.remove(selected);

                ArrayList<CheckInOutIssue> list = new ArrayList<>(observableCheckInOutIssueList);
                DataUtil.serialize(list,DataUtil.CHECK_IN_OUT_ISSUES_PATH);

            }

        }else{

            AlertMessage.setAlert(Alert.AlertType.ERROR,"Delete CheckInOutIssue",null,"You have to select a check in/out issue first");
        }
        viewIssue.getTableViewPointingIssue().getSelectionModel().clearSelection();
    }

    /**
     * Load checkInOutIssue.
     * */
    public void loadCheckInOutIssue(){
        ArrayList<CheckInOutIssue> list = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_ISSUES_PATH);

        if (list != null && !list.isEmpty()){
            for (CheckInOutIssue issue : list){
                if (!observableCheckInOutIssueList.contains(issue)){
                    observableCheckInOutIssueList.add(issue);
                }

            }

        }
        viewIssue.getTableViewPointingIssue().setItems(observableCheckInOutIssueList);
    }



}
