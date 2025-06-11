package fr.tours.univ.etu.principalapplication.View.EmployeeDetailView;

import fr.tours.univ.etu.principalapplication.Model.Durations.EmployeeWorkDuration;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.HireInfo.HireInfoModel;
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
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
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
     * TextFields for Hire Information.
     * */
    @FXML
    private TextField addressTextField;

    @FXML
    private TextField birthDateTextField;

    @FXML
    private TextField cityTextField;

    @FXML
    private TextField emailTextField;

    @FXML
    private TextField genderTextField;

    @FXML
    private TextField hireDateTextField;

    @FXML
    private TextField nbChildrenTextField;

    @FXML
    private TextField phoneTextField;

    @FXML
    private TextField salaryTextField;

    @FXML
    private TextField stateTextField;

    @FXML
    private TextField weddingStatusTextField;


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
     * @param location : URL to find ViewEmployeeDetail fxml file
     * @param resources : ResourceBundle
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

        addressTextField.setEditable(bool);
        birthDateTextField.setEditable(bool);
        cityTextField.setEditable(bool);
        emailTextField.setEditable(bool);
        genderTextField.setEditable(bool);
        hireDateTextField.setEditable(bool);
        nbChildrenTextField.setEditable(bool);
        phoneTextField.setEditable(bool);
        salaryTextField.setEditable(bool);
        stateTextField.setEditable(bool);
        weddingStatusTextField.setEditable(bool);

    }

    /**
     * Method used to fill all the textField with an employee hire information instance.
     * @param hireInfoModel : HireInfoModel
     * */
    public void fillHireTextFields(HireInfoModel hireInfoModel){
        birthDateTextField.setText("Birth Date : " + hireInfoModel.getBirthDate().toString());
        cityTextField.setText("City : " + hireInfoModel.getCity());
        addressTextField.setText("Address : " + hireInfoModel.getAddress());
        emailTextField.setText("Email : " + hireInfoModel.getEmail());
        genderTextField.setText("Gender : " + hireInfoModel.getGender());
        hireDateTextField.setText("Hire Date : " + hireInfoModel.getHireDate().toString());
        nbChildrenTextField.setText("Number Of Children : " + hireInfoModel.getNbChildren());
        phoneTextField.setText("Phone : " + hireInfoModel.getPhone());
        salaryTextField.setText("Salary : " + hireInfoModel.getSalary());
        stateTextField.setText("State : " + hireInfoModel.getState());
        weddingStatusTextField.setText("Wedding Status : " + hireInfoModel.getWeddingStatus());
    }

    /**
     * Method used to fill all the textFields and labels with an employee instance information.
     * @param employee : Employee
     * */
    public void fillTextsFieldAndLabels(Employee employee) {
        empIDTextField.setText("UUID : " + employee.getID().toString());
        nameTextField.setText("Name : " + employee.getName());
        surnameTextField.setText("Surname : " + employee.getSurname());
        deptmentTextField.setText("Department : " + employee.getDept());
        String status = employee.getStatus() != null ? employee.getStatus().toString() : "";
        statusTextField.setText("Status : " + status);
        arrivalTimeTextField.setText("Arrival Time : " + employee.getArrivalTime());
        departureTextField.setText("Departure Time : " + employee.getDepartureTime());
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

    /**
     * Method used to fill all the textField with an employee hire information instance.
     * @param hireInfoModel : HireInfoModel
     * */
    public void fillHireTextsFields(HireInfoModel hireInfoModel) {
        fillHireTextFields(hireInfoModel);
    }
}
