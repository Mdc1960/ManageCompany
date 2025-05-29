package fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutFirstModel;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView.ViewCheckInOutIssue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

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
                String checkDateIn;

                String departure;
                String checkDateOut;

                LocalTime localeTimeCheckIn = null;
                LocalTime localTimeEmpIn = null;

                LocalTime localeTimeCheckOut = null;
                LocalTime localTimeEmpOut = null;

                if (!check.isEmpty()){
                    checkDateIn = check.getFirst().getCheckIn();
                    if (!checkDateIn.equals("-")){
                        localeTimeCheckIn = LocalTime.parse(checkDateIn);
                    }

                    checkDateOut = check.getLast().getCheckOut();
                    if (!checkDateOut.equals("-")){
                        localeTimeCheckOut = LocalTime.parse(checkDateOut);
                    }

                }
                if (emp != null){
                    arrival = emp.getArrivalTime();
                    localTimeEmpIn = LocalTime.parse(arrival);

                    departure = emp.getDepartureTime();
                    localTimeEmpOut = LocalTime.parse(departure);
                }
                //System.out.println("map"+map);
                if(emp != null){

                    System.out.println(localeTimeCheckIn + "=" + localTimeEmpIn +"Employee Name" + emp.getName());
                    System.out.println(localeTimeCheckOut + "=" + localTimeEmpOut +"Employee Name" + emp.getName());

                    CheckInOutIssue modelCheckInOutIssueIn = new CheckInOutIssue();

                    if (localeTimeCheckIn != null){
                        modelCheckInOutIssueIn.setUuidFullName(emp.toString());
                        modelCheckInOutIssueIn.setDate(localeTimeCheckIn.toString());
                        if(localTimeEmpIn.isBefore(localeTimeCheckIn)){
                            modelCheckInOutIssueIn.setDescription("This employee check in late.");
                            if (!observableList.contains(modelCheckInOutIssueIn)){
                                observableList.add(modelCheckInOutIssueIn);
                            }
                        }else{
                            if (tolerateCheckIn(localeTimeCheckIn,localTimeEmpIn)){
                                modelCheckInOutIssueIn.setDescription("This employee check in early.");
                                if (!observableList.contains(modelCheckInOutIssueIn)){
                                    observableList.add(modelCheckInOutIssueIn);
                                }
                            }

                        }

                        viewIssue.getTableViewPointingIssue().setItems(observableList);
                    }

                    CheckInOutIssue modelCheckInOutIssueOut = new CheckInOutIssue();

                    if (localeTimeCheckOut != null){
                        modelCheckInOutIssueOut.setUuidFullName(emp.toString());
                        modelCheckInOutIssueOut.setDate(localeTimeCheckOut.toString());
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
        
    }

    private boolean tolerateCheckIn(LocalTime firstTime, LocalTime secondTime){
        return ((firstTime.getHour()*60 + firstTime.getMinute()) - (secondTime.getHour()*60 + secondTime.getMinute())) > 0;
    }

}
