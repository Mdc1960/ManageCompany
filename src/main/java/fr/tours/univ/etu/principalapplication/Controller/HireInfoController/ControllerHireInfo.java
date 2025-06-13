package fr.tours.univ.etu.principalapplication.Controller.HireInfoController;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.Model.HireInfo.HireInfoModel;
import fr.tours.univ.etu.principalapplication.Model.HireInfo.PaymentSlipModel;
import fr.tours.univ.etu.principalapplication.View.ExternalExportView.ViewExternalExport;
import fr.tours.univ.etu.principalapplication.View.HireInfoView.ViewHireInfo;
import fr.tours.univ.etu.principalapplication.View.HireInfoView.ViewPaymentSlip;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.File;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Objects;


/**
 * ControllerHireInfo class representing a controller for <i>ViewHireInfo</i><br>
 * and <i>ViewPaymentSlip</i>. This class is a <i>Singleton</i> one.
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
public class ControllerHireInfo {

    /**
     * An instance of ViewHireInfo.
     * */
    private ViewHireInfo viewHireInfo;

    /**
     * An instance of ViewPaymentSlip.
     * */
    private ViewPaymentSlip viewPaymentSlip;

    /**
     * String representing a request from <i>viewPaymentSlip</i>.
     * */
    private String paymentSlipRequest;

    /**
     * String representing a request from <i>viewHireInfo</i>.
     * */
    private String hireRequest;

    /**
     * An instance of an Employee.
     * */
    private Employee employee;

    /**
     * An instance of an HireInfoModel.
     * */
    private HireInfoModel hireInfoModel = new HireInfoModel();

    /**
     * ObservableList for HireInfoModel.
     * */
    public static final ObservableList<HireInfoModel> hireInfoModelObservableList = FXCollections.observableArrayList();

    /**
     * ObservableList for PaymentSlipModel.
     * */
    public static final ObservableList<PaymentSlipModel> paymentSlipModelObservableList = FXCollections.observableArrayList();

    private static final double CONST_HUNDRED = 100;

    private static final int CONST_LENGTH_PHONE_NUMBER = 12;

    private static final int CONST_TWENTY_EIGHT = 28;
    private static final int CONST_THIRTY = 30;

    /**
     * An instance of ControllerHireInfo.
     * */
    private static ControllerHireInfo instance;


    private ControllerHireInfo() {}

    /**
     * Getter for instance.
     * @return {@code instance} : ControllerHireInfo
     * */
    public static ControllerHireInfo getInstance() {
        if (instance == null) {
            instance = new ControllerHireInfo();
        }
        return instance;
    }

    /**
     * Getter for employee.
     * @return <code>employee</code> : Employee
     * */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * Setter for employee.
     * @param employee : Employee
     * */
    public void setEmployee(Employee employee) {
        this.employee = employee;
        fillHireInfoModelWithEmployeeInfo(employee);
        loadSpecificData(employee);
        fillTextArea(employee);
        loadPaymentSlip(employee);
    }

    /**
     * Set disable or able some contents in ViewHireInfo.
     * */
    public void setDisableOrAbleHireInfoContents() {
        if (hireInfoModelObservableList.isEmpty()) {
            viewHireInfo.getCheckBox().setVisible(false);
            viewHireInfo.getCheckLabel().setVisible(false);
            setDisableContents(false);
        }else{
            viewHireInfo.getCheckBox().setVisible(true);
            viewHireInfo.getCheckLabel().setVisible(true);
            setDisableContents(true);
        }
    }

    /**
     * Set on action checkBox in hireInfo view.
     * */
    public void setOnActionCheckBox() {
        viewHireInfo.getCheckBox().setOnAction(e -> {
            setDisableContents(!viewHireInfo.getCheckBox().isSelected());
        });
    }


    /**
     * Fill textArea with an employee information.
     * @param employee : Employee
     * */
    private void fillTextArea(Employee employee) {
        String uuid =       "UUID       : " + employee.getID().toString();
        String name =       "Name       : " + employee.getName();
        String surname =    "Surname    : " + employee.getSurname();
        String department = "Department : " + employee.getDept();
        String status =     "Status     : " + employee.getStatus();
        String inTime =     "Arrival    : " + employee.getArrivalTime();
        String outTime =    "Departure  : " + employee.getDepartureTime();

        String values = uuid + "\n" + name + "\n" + surname + "\n" + department + "\n" + status + "\n" + inTime + "\n" + outTime;

        viewHireInfo.getTextAreaForInfo().setText(values);

    }

    /**
     * Load a specific hire info data about a specific employee.
     * @param employee : Employee
     * */
    private void loadSpecificData(Employee employee) {
        ArrayList<HireInfoModel> list = DataUtil.deserialize(DataUtil.HIRE_INFO_PATH);

        if (list != null && !list.isEmpty()){
            hireInfoModelObservableList.clear();
            for (HireInfoModel hireInfoModel : list){
                if (Objects.equals(employee.getID(),hireInfoModel.getEmployeeId())){
                    if (!hireInfoModelObservableList.contains(hireInfoModel)){
                        hireInfoModelObservableList.add(hireInfoModel);
                    }
                }

            }
        }
    }

    /**
     * Load payment slip for a specific employee.
     * @param employee : Employee
     * */
    private void loadPaymentSlip(Employee employee){
        ArrayList<PaymentSlipModel> list = DataUtil.deserialize(DataUtil.PAYMENT_SLIP_INFO_PATH);

        if (list != null && !list.isEmpty()){
            paymentSlipModelObservableList.clear();
            for (PaymentSlipModel pay : list){
                if (Objects.equals(employee.getID(),pay.getUuid())){
                    if (!paymentSlipModelObservableList.contains(pay)){
                        paymentSlipModelObservableList.add(pay);
                    }
                }
            }
        }

    }

    /**
     * Fill hireInfoModel with employee information.
     * @param employee : Employee
     * */
    private void fillHireInfoModelWithEmployeeInfo(Employee employee) {
        hireInfoModel.setEmployeeId(employee.getID());
        hireInfoModel.setFirstName(employee.getName());
        hireInfoModel.setLastName(employee.getSurname());
    }

    private void setHireRequest(String hireRequest) {
        this.hireRequest = hireRequest;
    }

    public void setViewHireInfo(ViewHireInfo viewHireInfo) {
        this.viewHireInfo = viewHireInfo;
    }

    /**
     * Take request from ViewHireInfo.
     * @param hireRequest : String
     * */
    public void takeHireRequest(String hireRequest) {
        setHireRequest(hireRequest);
        manageHireRequest();
    }

    /**
     * Method used to manage viewHireInfo request.
     * */
    private void manageHireRequest() {
        switch (hireRequest){
            case PrincipalViewUtil.SAVE_HIRE_INFORMATION:
                try{
                    saveHireInfo();
                }catch(PrincipalException e){
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"HireInfo Error",null,e.getMessage());
                }catch(NumberFormatException e){
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"HireInfo salary Error",null,"Salary error : " + e.getMessage());
                }

                System.out.println("Hire Info saved");
                break;
            case PrincipalViewUtil.CLOSE_HIRE_INFORMATION:
                viewHireInfo.closeStage();
                System.out.println("Hire Info closed");
                break;
            case PrincipalViewUtil.HIRE_INFORMATION_FOR_PAYMENT_SLIP:
                answerPaymentSlip();
                System.out.println("Hire Info Payment Slip");
                break;
            case PrincipalViewUtil.MALE_HIRE_INFORMATION:
                answerMale();
                System.out.println("Hire Male");
                break;
            case PrincipalViewUtil.FEMALE_HIRE_INFORMATION:
                answerFemale();
                System.out.println("Hire Female");
                break;
            default:
                break;
        }
    }

    /**
     * Handle female radioButton click. If user click on it select/deselect it and deselect male radioButton.
     * */
    private void answerFemale() {
        viewHireInfo.getMaleRadioButton().setSelected(false);
    }

    /**
     * Handle male radioButton click. If user click on it select/deselect it and deselect female radioButton.
     * */
    private void answerMale() {
        viewHireInfo.getFemaleRadioButton().setSelected(false);
    }

    /**
     * Method executed when user click on payment slip button.
     * */
    private void answerPaymentSlip() {
        PrincipalViewUtil.initSalarySlipView();
        PrincipalViewUtil.showSalarySlipView();
        if (!hireInfoModelObservableList.isEmpty()){
            viewPaymentSlip.getSalaryTextField().setText(String.valueOf(hireInfoModelObservableList.getLast().getSalary()));
        }
        viewPaymentSlip.getTableView().setItems(paymentSlipModelObservableList);

    }

    /**
     * Method used to save an employee hire information.<br>
     * This method throw some exceptions when provided information are not correct.
     * @throws PrincipalException : Throw exception
     * */
    private void saveHireInfo() {

        LocalDate hireDate = viewHireInfo.getHireDatePicker().getValue();
        String salary = viewHireInfo.getSalaryTextField().getText();
        String email = viewHireInfo.getEmailTextField().getText();
        String address = viewHireInfo.getAddressTextField().getText();
        String phone = viewHireInfo.getPhoneTextField().getText();
        String city = viewHireInfo.getCityTextField().getText();
        String state = viewHireInfo.getStateTextField().getText();

        LocalDate birthDate = viewHireInfo.getBirthDatePicker().getValue();
        String weddingStatus = viewHireInfo.getWeddingStatusChoiceBox().getSelectionModel().getSelectedItem();
        String nbChildren = viewHireInfo.getNbChildrenTextField().getText();
        String gender = "";
        int nbRealChildren = PrincipalViewUtil.ZERO;

        if (viewHireInfo.getMaleRadioButton().isSelected()) {
            gender = "Male";
        }
        if (viewHireInfo.getFemaleRadioButton().isSelected()) {
            gender = "Female";
        }

        if (birthDate == null) {
            throwIssueIfMessageIsNull("Birthdate is null or empty.");
        } else {
            if (birthDate.isAfter(LocalDate.now())) {
                throwIssueIfMessageIsNull("Birthdate is after current date.");
            } else {
                hireInfoModel.setBirthDate(birthDate);
            }
        }

        if (gender.isEmpty()) {
            throwIssueIfMessageIsNull("Gender issue, you have to choose a gender (Male/Female).");
        } else {
            hireInfoModel.setGender(gender);
        }

        if (weddingStatus == null || weddingStatus.isEmpty()) {
            throwIssueIfMessageIsNull("Wedding status is null or empty.");
        } else {
            hireInfoModel.setWeddingStatus(weddingStatus);
        }

        if (nbChildren == null || nbChildren.isEmpty()) {
            throwIssueIfMessageIsNull("Number of children is null or empty.");
        } else {
            if (nbChildren.matches("[0-9]+")) {
                nbRealChildren = Integer.parseInt(nbChildren);
                hireInfoModel.setNbChildren(nbRealChildren);
            } else {
                throwIssueIfMessageIsNull("Number of children doesn't match expected value.");
            }
        }


        double realSalary = 0;

        if (hireDate == null) {
            throwIssueIfMessageIsNull("Hire date is null or empty.");
        } else {

            if (hireDate.isBefore(birthDate)) {
                throwIssueIfMessageIsNull("Hire date is before birthdate.");
            }


            if (hireDate.isAfter(LocalDate.now())) {
                throwIssueIfMessageIsNull("Hire date is after current date.");
            } else {
                hireInfoModel.setHireDate(hireDate);
            }
        }
        if (salary == null || salary.isEmpty()) {
            throwIssueIfMessageIsNull("Salary is null or empty.");
        } else {
            if (String.valueOf(salary.toCharArray()[PrincipalViewUtil.ZERO]).equals(String.valueOf(PrincipalViewUtil.ZERO))) {
                throwIssueIfMessageIsNull("Salary is zero.");
            } else {
                realSalary = Double.parseDouble(salary);
                hireInfoModel.setSalary(realSalary + nbRealChildren * CONST_HUNDRED);
            }
        }
        if (email == null || email.isEmpty()) {
            throwIssueIfMessageIsNull("Email is null or empty.");
        } else {

            if (!String.valueOf(email.toCharArray()[PrincipalViewUtil.ZERO]).matches("[a-z]")) {
                throwIssueIfMessageIsNull("Email have to start with a lower case letter.");
            }
            if (!String.valueOf(email.toCharArray()[email.length() - PrincipalViewUtil.ONE]).matches("[a-z]")) {
                throwIssueIfMessageIsNull("Email have to end with a lower case letter.");
            }
            if (countItem(email, "@") == PrincipalViewUtil.ZERO || countItem(email, "@") > PrincipalViewUtil.ONE) {
                throwIssueIfMessageIsNull("Email contains more than one @ or none @.");
            }
            if (email.matches("[a-z0-9.-]+@[a-z0-9.-]+")) {
                hireInfoModel.setEmail(email);
            }
        }
        if (phone == null || phone.isEmpty()) {
            throwIssueIfMessageIsNull("Phone is null or empty.");
        } else {
            if (phone.matches(("[0-9+]+"))){

                if (countItem(phone,"+") == PrincipalViewUtil.ZERO || countItem(phone,"+") > PrincipalViewUtil.ONE){
                    throwIssueIfMessageIsNull("Phone contains more than one + or none + signe.");
                }

                if (phone.length() != CONST_LENGTH_PHONE_NUMBER){
                    throwIssueIfMessageIsNull("Phone number should have eleven digits and start with a + signe.");
                }

                if (!String.valueOf(phone.toCharArray()[PrincipalViewUtil.ZERO]).matches("[+]")){
                    throwIssueIfMessageIsNull("Phone number have to start with a + signe.");
                }
                if (!String.valueOf(phone.toCharArray()[phone.length() - PrincipalViewUtil.ONE]).matches("[0-9]")){
                    throwIssueIfMessageIsNull("Phone number have to end with digit.");
                }
                hireInfoModel.setPhone(phone);
            }else{
                throwIssueIfMessageIsNull("Phone number is not correct");
            }
        }
        if (address == null || address.isEmpty()) {
            throwIssueIfMessageIsNull("Address is null or empty.");
        } else {

            if (address.matches("[a-z A-Z0-9-,]+")) {
                if (!String.valueOf(address.toCharArray()[PrincipalViewUtil.ZERO]).matches("[a-zA-Z0-9]")) {
                    throwIssueIfMessageIsNull("Address have to start with a letter or digit.");
                }
                if (!String.valueOf(address.toCharArray()[address.length() - PrincipalViewUtil.ONE]).matches("[a-zA-Z0-9]")) {
                    throwIssueIfMessageIsNull("Address have to end with a letter or digit.");
                }
                hireInfoModel.setAddress(address);
            } else {
                throwIssueIfMessageIsNull("Address is not correct. Address should be composed only with letters and digits.");
            }
        }
        if (city == null || city.isEmpty()) {
            throwIssueIfMessageIsNull("City is null or empty.");
        } else {
            if (city.matches("[a-z A-Z-]+")) {

                if (!String.valueOf(city.toCharArray()[PrincipalViewUtil.ZERO]).matches("[a-zA-Z]")) {
                    throwIssueIfMessageIsNull("City have to start with a letter.");
                }
                if (!String.valueOf(city.toCharArray()[city.length() - PrincipalViewUtil.ONE]).matches("[a-zA-Z]")) {
                    throwIssueIfMessageIsNull("City have to end with a letter.");
                }

                hireInfoModel.setCity(city);
            } else {
                throwIssueIfMessageIsNull("City is not correct");
            }
        }
        if (state == null || state.isEmpty()) {
            throwIssueIfMessageIsNull("State is null or empty.");
        } else {
            if (state.matches("[a-z A-Z-]+")) {

                if (!String.valueOf(state.toCharArray()[PrincipalViewUtil.ZERO]).matches("[a-zA-Z]")) {
                    throwIssueIfMessageIsNull("State have to start with a letter.");
                }
                if (!String.valueOf(state.toCharArray()[state.length() - PrincipalViewUtil.ONE]).matches("[a-zA-Z]")) {
                    throwIssueIfMessageIsNull("State have to end with a letter.");
                }

                hireInfoModel.setState(state);
            } else {
                throwIssueIfMessageIsNull("State is not correct");
            }
        }

        System.out.println("Hire For Employee : " + hireInfoModel);

        if (!hireInfoModelObservableList.contains(hireInfoModel)) {
            hireInfoModelObservableList.add(hireInfoModel);
        }

        DataUtil.loadAndSaveData(hireInfoModel, DataUtil.HIRE_INFO_PATH);

        clearTextFields();
    }


    /**
     * Count a number of time an item is in a base String.
     * @param base : String
     * @param item : String
     * @return <code>count</code> : int
     * */
    private int countItem(String base, String item){
        int count = PrincipalViewUtil.ZERO;
        char[] values = base.toCharArray();

        for (char c : values) {
            if (String.valueOf(c).equals(item)){
                count++;
            }
        }
        return count;
    }

    /**
     * Method used to throw an exception.
     * @param message : String
     * @throws PrincipalException : Throw exception
     * */
    private void throwIssueIfMessageIsNull(String message){
        throw new PrincipalException("Error, " + message);
    }

    /**
     * Clear all textFields.
     * */
    private void clearTextFields(){
        viewHireInfo.getHireDatePicker().setValue(null);
        viewHireInfo.getSalaryTextField().clear();
        viewHireInfo.getEmailTextField().clear();
        viewHireInfo.getAddressTextField().clear();
        viewHireInfo.getPhoneTextField().clear();
        viewHireInfo.getCityTextField().clear();
        viewHireInfo.getStateTextField().clear();
        viewHireInfo.getBirthDatePicker().setValue(null);
        viewHireInfo.getCheckBox().setSelected(false);
        viewHireInfo.getWeddingStatusChoiceBox().setValue(null);
        viewHireInfo.getNbChildrenTextField().clear();
        viewHireInfo.getMaleRadioButton().setSelected(false);
        viewHireInfo.getFemaleRadioButton().setSelected(false);
    }

    /**
     * Set disable some contents in viewHireInfo.
     * @param disable : boolean
     * */
    private void setDisableContents(boolean disable) {
        viewHireInfo.getHireDatePicker().setDisable(disable);
        viewHireInfo.getSalaryTextField().setDisable(disable);
        viewHireInfo.getEmailTextField().setDisable(disable);
        viewHireInfo.getAddressTextField().setDisable(disable);
        viewHireInfo.getPhoneTextField().setDisable(disable);
        viewHireInfo.getCityTextField().setDisable(disable);
        viewHireInfo.getStateTextField().setDisable(disable);
        viewHireInfo.getBirthDatePicker().setDisable(disable);
        viewHireInfo.getWeddingStatusChoiceBox().setDisable(disable);
        viewHireInfo.getNbChildrenTextField().setDisable(disable);
        viewHireInfo.getMaleRadioButton().setDisable(disable);
        viewHireInfo.getFemaleRadioButton().setDisable(disable);
    }

    /*--------------------------------PAYMENT SLIP-------------------------------------*/

    /**
     * An instance of PaymentSlipModel.
     * */
    private PaymentSlipModel paymentSlipModel;


    public void setViewPaymentSlip(ViewPaymentSlip viewPaymentSlip) {
        this.viewPaymentSlip = viewPaymentSlip;
    }

    /**
     * Take request from payment slip view.
     * @param request : String
     * */
    public void takePaymentSlipRequest(String request){
        paymentSlipRequest = request;
        managePaymentSlipRequest();
    }

    /**
     * Manage request from ViewPaymentSlip.
     * */
    private void managePaymentSlipRequest() {
        switch (paymentSlipRequest){
            case PrincipalViewUtil.CLOSE_PAYMENT_SLIP:
                answerClosePaymentSlip();
                System.out.println("Close Payment Slip");
                break;
            case PrincipalViewUtil.EXPORT_PAYMENT_SLIP:
                answerExportPaymentSlip();
                System.out.println("Export Payment Slip");
                break;
            case PrincipalViewUtil.SAVE_PAYMENT_SLIP:
                try{
                    answerSavePaymentSlip();
                }catch (PrincipalException e){
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Payment Slip Error",null,e.getMessage());
                }catch (NullPointerException | NumberFormatException e){
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Prime Error",null,e.getMessage());
                }

                System.out.println("Save Payment Slip");
                break;
            default:
                break;
        }
    }

    /**
     * Method used to close viewPaymentSlip.
     * */
    private void answerClosePaymentSlip() {
        PrincipalViewUtil.paymentSlipStage.close();
    }

    /**
     * Method used to export employee payment slip into <code>.csv</code> format.
     * */
    private void answerExportPaymentSlip() {
        ViewExternalExport viewExternalExport = new ViewExternalExport("Export Payment Slip");

        Stage stage = new Stage();

        File externalFile = viewExternalExport.getFileChooser().showSaveDialog(stage);

        if (externalFile != null) {
            System.out.println("External Export File : " + externalFile.getAbsolutePath());
            System.out.println("External Export File Path : " + externalFile.getPath());

            savePaymentSlipInCsvFormat(externalFile.getAbsolutePath());

        }

    }

    /**
     * Save payment slip in <code>.csv</code> format.
     * @param path : String
     * */
    private void savePaymentSlipInCsvFormat(String path){
        System.out.println("Saved : " + path);


        TableView<PaymentSlipModel> tableView = viewPaymentSlip.getTableView();

        if (!tableView.getItems().isEmpty()){
            DataUtil.exportDataInCsvFormat(path,tableView);
        }else{
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Export Issue",null,"You cannot export an empty checkInOutTableView");
        }
    }

    /**
     * Method used to save employee payment slip.<br>
     * This method throw some exceptions when provided information are not correct.
     * @throws PrincipalException : Throw exception
     * */
    private void answerSavePaymentSlip() {
        LocalDate month = viewPaymentSlip.getMonthToPay().getValue();
        LocalDate startMonth = viewPaymentSlip.getStartMonth().getValue();
        LocalDate endMonth = viewPaymentSlip.getEndMonth().getValue();
        String salary = viewPaymentSlip.getSalaryTextField().getText();
        String prime = viewPaymentSlip.getPrimeTextField().getText();

        String stringStartMonth;
        String stringEndMonth;

        paymentSlipModel = new PaymentSlipModel();

        if (hireInfoModelObservableList.isEmpty()){
            throwIssueIfMessageIsNull("You cannot save the payment slip for this employee yet.\nPlease make sure you have configure this employee hire information.");
        }

        if (month == null){
            throwIssueIfMessageIsNull("Month to pay is required.");
        }else{

            if (month.isBefore(hireInfoModelObservableList.getLast().getHireDate())){
                throwIssueIfMessageIsNull("Month to pay is before Hire date : " + hireInfoModelObservableList.getLast().getHireDate());
            }

            if (month.isAfter(LocalDate.now())){
                throwIssueIfMessageIsNull("Month to pay is after current date.");
            }else{
                paymentSlipModel.setMonth(month);
            }
        }

        if (startMonth == null || endMonth == null){
            throwIssueIfMessageIsNull("Start or end month is required.");
        }else{

            if (startMonth.isBefore(month)){
                throwIssueIfMessageIsNull("Start date is before month date to pay.");
            }

            if (startMonth.isAfter(LocalDate.now()) || endMonth.isAfter(LocalDate.now())){
                throwIssueIfMessageIsNull("Start or End date is after current date.");
            }else{

                if (startMonth.getYear() == endMonth.getYear()){
                    if (startMonth.getMonth() == endMonth.getMonth()){
                        if ( ((endMonth.getDayOfYear() - startMonth.getDayOfYear()) >= CONST_TWENTY_EIGHT) && ((endMonth.getDayOfYear() - startMonth.getDayOfYear()) <= CONST_THIRTY)){
                            System.out.println("Day ::: " + (endMonth.getDayOfYear() - startMonth.getDayOfYear()));
                            stringStartMonth = startMonth.toString();
                            stringEndMonth = endMonth.toString();
                            paymentSlipModel.setDateRange(stringStartMonth + " & " + stringEndMonth);
                        }else{
                            throwIssueIfMessageIsNull("Date range doesn't set. The duration between start and end month have to be greater than or equal to one month.");
                        }
                    }else{
                        if (startMonth.isAfter(endMonth)){
                            throwIssueIfMessageIsNull("Start month is after end month.");
                        }else{
                            if ((endMonth.getDayOfYear() - startMonth.getDayOfYear())/CONST_THIRTY >= PrincipalViewUtil.ONE){
                                System.out.println("Day Divide ::: " + (endMonth.getDayOfYear() - startMonth.getDayOfYear())/CONST_THIRTY);
                                stringStartMonth = startMonth.toString();
                                stringEndMonth = endMonth.toString();
                                paymentSlipModel.setDateRange(stringStartMonth + " & " + stringEndMonth);
                            }else {
                                throwIssueIfMessageIsNull("Date range doesn't set. The duration between start and end month have to be greater than or equal to one month.");
                            }
                        }
                    }

                }else{

                    if (startMonth.isAfter(endMonth)){
                        throwIssueIfMessageIsNull("Start date is after end date.");
                    }else{
                        System.out.println("Date range : " + ChronoUnit.MONTHS.between(endMonth,startMonth));
                        if (ChronoUnit.MONTHS.between(startMonth,endMonth) > PrincipalViewUtil.ZERO){
                            System.out.println("Date range : " + ChronoUnit.MONTHS.between(endMonth,startMonth));
                            stringStartMonth = startMonth.toString();
                            stringEndMonth = endMonth.toString();
                            paymentSlipModel.setDateRange(stringStartMonth + " & " + stringEndMonth);
                        }else{
                            throwIssueIfMessageIsNull("Date range doesn't set. The duration between start and end month have to be greater than or equal to one month.");
                        }
                    }
                }

            }
        }
        if (prime.matches("[0-9.]+")){
            String s = String.valueOf(prime.toCharArray()[PrincipalViewUtil.ZERO]);

            if (s.equals("0") || s.equals(".") || String.valueOf(prime.toCharArray()[prime.length()-1]).equals(".")){
                throwIssueIfMessageIsNull("Prime value is not correct. You have to set a double format (i.e : 150.25).");
            }else{
                if (countItem(prime,".") <= PrincipalViewUtil.ONE){
                    double realPrime = Double.parseDouble(prime);
                    paymentSlipModel.setPrime(realPrime);
                }else{
                    throwIssueIfMessageIsNull("Prime value is not correct. You have to set a double format (i.e : 150.25).");
                }
            }
        }else{
            throwIssueIfMessageIsNull("Prime value is not correct. You have to set a double format (i.e : 150.25).");
        }

        paymentSlipModel.setSalary(Double.parseDouble(salary) + paymentSlipModel.getPrime());

        if (!hireInfoModelObservableList.isEmpty()){
            paymentSlipModel.setUuid(hireInfoModelObservableList.getLast().getEmployeeId());
            paymentSlipModel.setHireDate(hireInfoModelObservableList.getLast().getHireDate());
            paymentSlipModel.setName(hireInfoModelObservableList.getLast().getFirstName());
            paymentSlipModel.setSurname(hireInfoModelObservableList.getLast().getLastName());

            paymentSlipModelObservableList.add(paymentSlipModel);

            viewPaymentSlip.getTableView().setItems(paymentSlipModelObservableList);

            DataUtil.loadAndSaveData(paymentSlipModel,DataUtil.PAYMENT_SLIP_INFO_PATH);
        }


    }




    /*--------------------------------PAYMENT SLIP-------------------------------------*/



}
