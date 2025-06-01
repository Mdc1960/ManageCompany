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

    public static final HashMap<Employee, ArrayList<CheckInOutModel>> map = new HashMap<>();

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

                        System.err.println("IN ::: " + empTime + "?=?" + checkInTime);

                        if (checkInTime.isAfter(empTime)) {

                            pointingIncident.setMessage("This employee check in late.");


                        }else{
                            pointingIncident.setMessage("This employee check in early.");

                        }
                        checkInOutIssue.setDate(checkInOutIssue.getCheckInOutModel().getDayPointing());
                        checkInOutIssue.setDescription(pointingIncident.getMessage());

                        DataUtil.loadAndSaveData(checkInOutIssue,DataUtil.CHECK_IN_OUT_ISSUES_PATH);


                    }
                }


                if (!check.isEmpty()) {

                    if (!check.getLast().getCheckOut().equals("-")){

                        LocalTime empTime = LocalTime.parse(employee.getDepartureTime(), PrincipalViewUtil.timeFormatter);
                        LocalTime checkOutTime = LocalTime.parse(check.getLast().getCheckOut(), PrincipalViewUtil.timeFormatter);

                        System.err.println("OUT ::: " + empTime + "?=?" + checkOutTime);

                        if (checkOutTime.isAfter(empTime)) {
                            checkInOutIssue.setDate(checkInOutIssue.getCheckInOutModel().getDayPointing());
                            checkInOutIssue.setDescription(pointingIncident.getMessage());
                            DataUtil.loadAndSaveData(checkInOutIssue,DataUtil.CHECK_IN_OUT_ISSUES_PATH);

                            pointingIncident.setMessage("This employee check out late.");
                        }else{
                            if (empTime.getHour() == checkOutTime.getHour()) {
                                if (empTime.getMinute() > checkOutTime.getMinute()) {
                                    if (checkOutTime.getMinute() >= empTime.getMinute() - 1) {
                                        pointingIncident.setMessage("This employee check out early.");
                                    }
                                }
                            }
                            checkInOutIssue.setDate(checkInOutIssue.getCheckInOutModel().getDayPointing());
                            checkInOutIssue.setDescription(pointingIncident.getMessage());
                            DataUtil.loadAndSaveData(checkInOutIssue,DataUtil.CHECK_IN_OUT_ISSUES_PATH);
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

    private void getEmployeePointing(){


        ArrayList<CheckInOutModel> listDeserialize = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);
        ArrayList<Employee> listEmployeeDeserialize = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (listDeserialize != null && !listDeserialize.isEmpty()){
            if (listEmployeeDeserialize != null && !listEmployeeDeserialize.isEmpty()){
                for(Employee emp : listEmployeeDeserialize){
                    ArrayList<CheckInOutModel> checkInOutModels = new ArrayList<>();
                    for(CheckInOutModel check: listDeserialize){
                        if(Objects.equals(emp.getID(),check.getEmployeeId())){
                            checkInOutModels.add(check);
                        }
                    }
                    map.put(emp, checkInOutModels);
                }
            }
        }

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

    /*public void loadCheckInOutIssue(){

        getEmployeePointing();

        if (map != null && !map.isEmpty()){
            map.forEach((emp,check)->{
                String dateIn = null;
                String dateOut = null;
                String arrival;
                String checkDateIn;

                String departure;
                String checkDateOut;

                LocalTime localeTimeCheckIn = null;
                LocalTime localTimeEmpIn;

                LocalTime localeTimeCheckOut = null;
                LocalTime localTimeEmpOut;

                if (!check.isEmpty()){
                    dateIn = check.getFirst().getDayPointing();
                    checkDateIn = check.getFirst().getCheckIn();
                    if (!checkDateIn.equals("-")){
                        localeTimeCheckIn = LocalTime.parse(checkDateIn);
                    }

                    dateOut = check.getLast().getDayPointing();
                    checkDateOut = check.getLast().getCheckOut();
                    if (!checkDateOut.equals("-")){
                        localeTimeCheckOut = LocalTime.parse(checkDateOut);
                    }

                }


                if(emp != null){

                    arrival = emp.getArrivalTime();
                    localTimeEmpIn = LocalTime.parse(arrival);

                    departure = emp.getDepartureTime();
                    localTimeEmpOut = LocalTime.parse(departure);

                    System.out.println(localeTimeCheckIn + "=" + localTimeEmpIn +"Employee Name" + emp.getName());
                    System.out.println(localeTimeCheckOut + "=" + localTimeEmpOut +"Employee Name" + emp.getName());

                    CheckInOutIssue modelCheckInOutIssueIn = new CheckInOutIssue();

                    if (localeTimeCheckIn != null){
                        modelCheckInOutIssueIn.setUuidFullName(emp.toString());
                        modelCheckInOutIssueIn.setDate(dateIn + "    &   " + localeTimeCheckIn);
                        if(localTimeEmpIn.isBefore(localeTimeCheckIn)){
                            modelCheckInOutIssueIn.setDescription("This employee check in late.");
                            if (!observableList.contains(modelCheckInOutIssueIn)){
                                observableList.add(modelCheckInOutIssueIn);
                            }
                        }else{

                            modelCheckInOutIssueIn.setDescription("This employee check in early.");
                            if (!observableList.contains(modelCheckInOutIssueIn)){
                                observableList.add(modelCheckInOutIssueIn);
                            }

                        }

                        viewIssue.getTableViewPointingIssue().setItems(observableList);
                    }

                    CheckInOutIssue modelCheckInOutIssueOut = new CheckInOutIssue();

                    if (localeTimeCheckOut != null){
                        modelCheckInOutIssueOut.setUuidFullName(emp.toString());
                        modelCheckInOutIssueOut.setDate(dateOut + "    &   " + localeTimeCheckOut);
                        if (localeTimeCheckOut.isAfter(localTimeEmpOut)){
                            modelCheckInOutIssueOut.setDescription("This employee check out late.");
                        }else{
                            modelCheckInOutIssueOut.setDescription("This employee check out early.");
                        }

                        if (!observableList.contains(modelCheckInOutIssueOut)){
                            observableList.add(modelCheckInOutIssueOut);
                        }
                        viewIssue.getTableViewPointingIssue().setItems(observableList);
                    }

                }
            });
        }
        
    }*/

    private boolean tolerateCheckIn(LocalTime firstTime, LocalTime secondTime){
        return ((firstTime.getHour()*60 + firstTime.getMinute()) - (secondTime.getHour()*60 + secondTime.getMinute())) > 0;
    }

}
