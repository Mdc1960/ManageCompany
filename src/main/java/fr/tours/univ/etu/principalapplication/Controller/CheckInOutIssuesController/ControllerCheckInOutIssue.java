package fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.PointingIncident;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView.ViewCheckInOutIssue;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.util.Duration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/***/
public class ControllerCheckInOutIssue {

    private String checkInOutIssueManageRequest;

    private ControllerCheckInOutIssue() {

    }


    public static final ObservableList<CheckInOutIssue> observableCheckInOutIssueList = FXCollections.observableArrayList();


    private static ControllerCheckInOutIssue instance;

    public void setViewIssue(ViewCheckInOutIssue viewIssue) {
        this.viewIssue = viewIssue;
    }

    private ViewCheckInOutIssue viewIssue;

    private static CheckInOutIssue checkInOutIssue;
    private static PointingIncident pointingIncident;
    private static CheckInOutModel checkInOut;




    public static void takeCheckInOutIssue(PointingIncident incident,CheckInOutModel checkInOutModel) {
        getInstance();
        new Thread(()->{
            pointingIncident = incident;
            checkInOut = checkInOutModel;
            managePointingIncident();
        }).start();
    }

    private static void managePointingIncident() {

        if (pointingIncident != null && pointingIncident.getType() == 3) {
            checkInOutIssue = new CheckInOutIssue();
            checkInOutIssue.setCheckInOutModel(checkInOut);
            Employee employee = ControllerPrincipal.findEmployeeByUUID(checkInOutIssue.getCheckInOutModel().getEmployeeId());

            if (employee != null) {

                ArrayList<CheckInOutModel> check = ControllerPrincipal.getAnEmployeePointingByDate(
                        checkInOutIssue.getCheckInOutModel().getEmployeeId(),
                        LocalDate.parse(checkInOutIssue.getCheckInOutModel().getDayPointing(), PrincipalViewUtil.dateFormatter)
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
                        checkInOutIssue.setDate(checkInOutIssue.getCheckInOutModel().getDayPointing() + "    &   " + check.getFirst().getCheckIn());
                        checkInOutIssue.setDescription(pointingIncident.getMessage());

                        DataUtil.loadAndSaveData(checkInOutIssue,DataUtil.CHECK_IN_OUT_ISSUES_PATH);


                    }
                }


                if (!check.isEmpty()) {

                    if (!check.getLast().getCheckOut().equals("-")){

                        LocalTime empTime = LocalTime.parse(employee.getDepartureTime(), PrincipalViewUtil.timeFormatter);
                        LocalTime checkOutTime = LocalTime.parse(check.getLast().getCheckOut(), PrincipalViewUtil.timeFormatter);

                        if (checkOutTime.isAfter(empTime)) {
                            pointingIncident.setMessage("This employee check out late.");

                            checkInOutIssue.setDate(checkInOutIssue.getCheckInOutModel().getDayPointing() + "    &   " + check.getLast().getCheckOut());
                            checkInOutIssue.setDescription(pointingIncident.getMessage());
                            DataUtil.loadAndSaveData(checkInOutIssue,DataUtil.CHECK_IN_OUT_ISSUES_PATH);

                        }else{
                            if (empTime.getHour() == checkOutTime.getHour()) {
                                if (empTime.getMinute() > checkOutTime.getMinute()) {
                                    if (checkOutTime.getMinute() >= empTime.getMinute() - 5) {

                                        pointingIncident.setMessage("This employee check out early.");

                                        checkInOutIssue.setDate(checkInOutIssue.getCheckInOutModel().getDayPointing() + "    &   " + check.getLast().getCheckOut());
                                        checkInOutIssue.setDescription(pointingIncident.getMessage());
                                        DataUtil.loadAndSaveData(checkInOutIssue,DataUtil.CHECK_IN_OUT_ISSUES_PATH);
                                    }
                                }
                            }

                        }


                    }

                }

            }

        }
    }


    public static ControllerCheckInOutIssue getInstance(){
        if(instance == null){
            instance = new ControllerCheckInOutIssue();
        }
        return instance;
    }

    public void takeCheckInOutIssuesManageRequest(String checkInOutIssueManageRequest) {
        this.checkInOutIssueManageRequest = checkInOutIssueManageRequest;
        manageRequest();
    }

    private void manageRequest() {
        switch (checkInOutIssueManageRequest){
            case "Delete":
                answerDelete();
                System.out.println("Delete affected");
                break;
            case "Reset":
                answerReset();
                System.out.println("Reset affected");
                break;
            case "Close":
                viewIssue.closeStage();
                System.out.println("Close affected");
                break;


            default:
                break;
        }
    }

    private void answerReset() {
    }

    private void answerDelete() {
    }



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
