package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Durations.EmployeeWorkDuration;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class EmployeeDetailController implements Initializable {

    @FXML
    private TextField arrivalTimeTextField;

    @FXML
    private Button close;

    @FXML
    private TextField departureTextField;

    @FXML
    private TextField deptmentTextField;

    @FXML
    private TextField dueTimeTextField;

    @FXML
    private TextField durationTextField;

    @FXML
    private TextField plusTimeTextField;

    @FXML
    private TextField empIDTextField;

    @FXML
    private Label inFriday;

    @FXML
    private Label inMonday;

    @FXML
    private Label inSaturday;

    @FXML
    private Label inSunday;

    @FXML
    private Label inThursday;

    @FXML
    private Label inTuesday;

    @FXML
    private Label inWednesday;

    @FXML
    private TextField nameTextField;

    @FXML
    private Label outFriday;

    @FXML
    private Label outMonday;

    @FXML
    private Label outSaturday;

    @FXML
    private Label outSunday;

    @FXML
    private Label outThursday;

    @FXML
    private Label outTuesday;

    @FXML
    private Label outWednesday;


    @FXML
    private TextField statusTextField;

    @FXML
    private TextField surnameTextField;

    @FXML
    void handleClose() {
        System.out.println("Close detail");
        PrincipalUtil.closeDetail();
        ViewPrincipalEmployee.setDetailAble();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setTextFieldEditable(false);
        System.out.println("Employee Detail");
    }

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

    public void fillTimeBalance(EmployeeWorkDuration employeeWorkDuration) {
        if (employeeWorkDuration.getExpectedWorkDuration() > employeeWorkDuration.getActualWorkDuration()) {
            long min = employeeWorkDuration.getActualWorkDuration() - employeeWorkDuration.getExpectedWorkDuration();
            dueTimeTextField.setText(min + " min");
            plusTimeTextField.setText(0 + " min");
        }else{
            long max = employeeWorkDuration.getActualWorkDuration() - employeeWorkDuration.getExpectedWorkDuration();
            plusTimeTextField.setText(max + " min");
            dueTimeTextField.setText(0 + " min");
        }

        durationTextField.setText(employeeWorkDuration.getActualWorkDuration() + " min");

    }
}
