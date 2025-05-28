package fr.tours.univ.etu.principalapplication.View.EmployeeDetailView;

import fr.tours.univ.etu.principalapplication.Model.Durations.EmployeeWorkDuration;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import fr.tours.univ.etu.principalapplication.View.ViewPrincipalEmployee;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;


/**
 * EmployeeDetailController class representing a controller for <i>Employee detail</i> view<br>
 * which shows <i>Information</i> about <i>Employee</i> and his time balance.
 *
 * @author SUPER CODEURS
 * @version 1.0
 */
public class ViewEmployeeDetail implements Initializable {

    /**
     * Arrival time TextField.
     * */
    @FXML
    private TextField arrivalTimeTextField;

    /**
     * Button used to close <i>Employee detail</i> view.
     * */
    @FXML
    private Button close;

    /**
     * Departure textField.
     * */
    @FXML
    private TextField departureTextField;

    /**
     * Department textField.
     * */
    @FXML
    private TextField deptmentTextField;

    /**
     * DueTime textField to show an employee due time.
     * */
    @FXML
    private TextField dueTimeTextField;

    /**
     * Duration textField to show an employee work time.
     * */
    @FXML
    private TextField durationTextField;

    /**
     * PlusTime textField to show an employee extra time.
     * */
    @FXML
    private TextField plusTimeTextField;

    /**
     * TextField to show an employee UUID.
     * */
    @FXML
    private TextField empIDTextField;

    /**
     * Label to display <i>Friday</i> check in time.
     * */
    @FXML
    private Label inFriday;

    /**
     * Label to display <i>Monday</i> check in time.
     * */
    @FXML
    private Label inMonday;

    /**
     * Label to display <i>Saturday</i> check in time.
     * */
    @FXML
    private Label inSaturday;

    /**
     * Label to display <i>Sunday</i> check in time.
     * */
    @FXML
    private Label inSunday;

    /**
     * Label to display <i>Thursday</i> check in time.
     * */
    @FXML
    private Label inThursday;

    /**
     * Label to display <i>Tuesday</i> check in time.
     * */
    @FXML
    private Label inTuesday;

    /**
     * Label to display <i>Wednesday</i> check in time.
     * */
    @FXML
    private Label inWednesday;

    /**
     * TextField to display an employee name.
     * */
    @FXML
    private TextField nameTextField;

    /**
     * Label to display <i>Friday</i> check out time.
     * */
    @FXML
    private Label outFriday;

    /**
     * Label to display <i>Monday</i> check out time.
     * */
    @FXML
    private Label outMonday;

    /**
     * Label to display <i>Saturday</i> check out time.
     * */
    @FXML
    private Label outSaturday;

    /**
     * Label to display <i>Sunday</i> check out time.
     * */
    @FXML
    private Label outSunday;

    /**
     * Label to display <i>Thursday</i> check out time.
     * */
    @FXML
    private Label outThursday;

    /**
     * Label to display <i>Tuesday</i> check out time.
     * */
    @FXML
    private Label outTuesday;

    /**
     * Label to display <i>Wednesday</i> check out time.
     * */
    @FXML
    private Label outWednesday;

    /**
     * TextField to display an employee status.
     * */
    @FXML
    private TextField statusTextField;

    /**
     * TextField to display an employee surname.
     * */
    @FXML
    private TextField surnameTextField;

    /**
     * String representing <i>min</i>.
     * */
    private static final String MINUTE = " min";

    /**
     * Method used to close <i>Employee detail</i> view interface.
     * */
    @FXML
    void handleClose() {
        System.out.println("Close detail");
        PrincipalViewUtil.closeDetail();
        ViewPrincipalEmployee.setDetailAble();
    }

    /**
     * Method called to initialize <i>Employee detail</i> view interface.
     * */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setTextFieldEditable(false);
        System.out.println("Employee Detail");
    }

    /**
     * Method used to set textFields disable or not.<br>
     * @param bool : boolean
     * */
    private void setTextFieldEditable(Boolean bool){
        arrivalTimeTextField.setEditable(bool);
        departureTextField.setEditable(bool);
        deptmentTextField.setEditable(bool);
        dueTimeTextField.setEditable(bool);
        durationTextField.setEditable(bool);
        empIDTextField.setEditable(bool);
        statusTextField.setEditable(bool);
        surnameTextField.setEditable(bool);
        plusTimeTextField.setEditable(bool);
        nameTextField.setEditable(bool);
    }

    /**
     * Method used to fill all the textFields and labels with an employee instance information.
     * @param employee : Employee
     * */
    public void fillTextsFieldAndLabels(Employee employee) {
        empIDTextField.setText(employee.getID().toString());
        nameTextField.setText(employee.getName());
        surnameTextField.setText(employee.getSurname());
        deptmentTextField.setText(employee.getDept());
        statusTextField.setText(employee.getStatus() != null ? employee.getStatus().toString() : "");
        arrivalTimeTextField.setText(employee.getArrivalTime());
        departureTextField.setText(employee.getDepartureTime());
        fillAllLabel(employee.getArrivalTime(),employee.getDepartureTime());
    }

    /**
     * Method used to set all labels a specific value.
     * @param arrivalTime : String
     * @param departureTime : String
     * */
    private void fillAllLabel(String arrivalTime, String departureTime) {
        inMonday.setText(arrivalTime);
        inTuesday.setText(arrivalTime);
        inWednesday.setText(arrivalTime);
        inThursday.setText(arrivalTime);
        inFriday.setText(arrivalTime);
        inSaturday.setText(arrivalTime);
        inSunday.setText(arrivalTime);

        outMonday.setText(departureTime);
        outTuesday.setText(departureTime);
        outWednesday.setText(departureTime);
        outThursday.setText(departureTime);
        outFriday.setText(departureTime);
        outSaturday.setText(departureTime);
        outSunday.setText(departureTime);
    }

    /**
     * Method used to determine an employee time balance and display it into textFields.
     * @param employeeWorkDuration : EmployeeWorkDuration
     * */
    public void fillTimeBalance(EmployeeWorkDuration employeeWorkDuration) {
        if (employeeWorkDuration.getExpectedWorkDuration() > employeeWorkDuration.getActualWorkDuration()) {
            long min = employeeWorkDuration.getActualWorkDuration() - employeeWorkDuration.getExpectedWorkDuration();
            dueTimeTextField.setText(min + MINUTE);
            plusTimeTextField.setText(PrincipalViewUtil.ZERO + MINUTE);
        }else{
            long max = employeeWorkDuration.getActualWorkDuration() - employeeWorkDuration.getExpectedWorkDuration();
            plusTimeTextField.setText(max + MINUTE);
            dueTimeTextField.setText(PrincipalViewUtil.ZERO + MINUTE);
        }

        durationTextField.setText(employeeWorkDuration.getActualWorkDuration() + MINUTE);

    }
}
