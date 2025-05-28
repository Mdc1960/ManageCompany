package fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutFirstModel;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView.ViewCheckInOutIssue;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/***/
public class ControllerCheckInOutIssue {
    private String requestIssue;
    private ControllerCheckInOutIssue() {

    }

    public static final HashMap<Employee, ArrayList<CheckInOutFirstModel>> map = new HashMap<>();

    private static final ObservableList<CheckInOutIssue> observableList = FXCollections.observableArrayList();


    private static ControllerCheckInOutIssue instance;

    public void setViewIssue(ViewCheckInOutIssue viewIssue) {
        this.viewIssue = viewIssue;
    }

    private ViewCheckInOutIssue viewIssue;


    public static ControllerCheckInOutIssue getInstance(){
        if(instance == null){
            instance = new ControllerCheckInOutIssue();
        }
        return instance;
    }
    public void takeCheckInOutIssuesRequest(String checkInOutIssue) {
        requestIssue = checkInOutIssue;
        manageRequest();
    }

    private void manageRequest() {
        switch (requestIssue){
            case "Delete":
                System.out.println("Delete affected");
                break;
            case "Reset":
                System.out.println("Reset affected");
                break;
            case "Close":
                System.out.println("Close affected");
                break;


            default:
                break;
        }
    }

    private void getEmployeePointing(){


        ArrayList<CheckInOutFirstModel> listDeserialize = DataUtil.deserialize(DataUtil.FIRST_CHECK_IN_OUT_PATH);
        ArrayList<Employee> listEmployeeDeserialize = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (listDeserialize != null && !listDeserialize.isEmpty()){
            if (listEmployeeDeserialize != null && !listEmployeeDeserialize.isEmpty()){
                for(Employee emp : listEmployeeDeserialize){
                    ArrayList<CheckInOutFirstModel> checkInOutFirstModels = new ArrayList<>();
                    for(CheckInOutFirstModel check: listDeserialize){
                        if(Objects.equals(emp.getID(),check.getEmployeeId())){
                            checkInOutFirstModels.add(check);
                        }
                    }
                    map.put(emp, checkInOutFirstModels);
                }
            }
        }

    }

    public void loadCheckInOutIssue(){

        getEmployeePointing();

        if (map != null && !map.isEmpty()){
            map.forEach((emp,check)->{
                String arrival;
                String checkDate;

                LocalTime localeTimeCheck = null;
                LocalTime localTimeEmp = null;
                if (!check.isEmpty()){
                    checkDate = check.getFirst().getCheckIn();
                    localeTimeCheck = LocalTime.parse(checkDate);
                }
                if (emp != null){
                    arrival = emp.getArrivalTime();
                    localTimeEmp = LocalTime.parse(arrival);
                }
                //System.out.println("map"+map);
                if(emp != null){
                    System.out.println(localeTimeCheck + "=" + localTimeEmp +"Employee Name" + emp.getName());
                    CheckInOutIssue modelCheckInOutIssue = new CheckInOutIssue();

                    if (localeTimeCheck != null){
                        if(localTimeEmp.isBefore(localeTimeCheck)){
                            modelCheckInOutIssue.setUUIDFullName(emp.toString());
                            modelCheckInOutIssue.setDate(localeTimeCheck.toString());
                            modelCheckInOutIssue.setDescription("This employee check in late");
                            observableList.add(modelCheckInOutIssue);
                            viewIssue.getTableViewPointingIssue().setItems(observableList);

                        }
                    }

                }
            });
        }
        
    }

}
