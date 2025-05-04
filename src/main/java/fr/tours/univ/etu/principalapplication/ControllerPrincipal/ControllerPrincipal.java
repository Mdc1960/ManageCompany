package fr.tours.univ.etu.principalapplication.ControllerPrincipal;

import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.DataCenter.FileManager.FileManager;
import fr.tours.univ.etu.principalapplication.Issues.ViewIssue;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.AddPointing.AddNewPointing;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.SettingsUtil;
import fr.tours.univ.etu.principalapplication.Server.Server;
import fr.tours.univ.etu.principalapplication.Settings.SettingsModel;
import fr.tours.univ.etu.principalapplication.Settings.SettingsView;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewAddPointing;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewDepartment;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewPrincipalApp;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewPrincipalEmployee;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.util.ArrayList;

/**
 * ControllerPrincipal class representing a <i>Mediator</i> between <i>View</i><br>
 * and <i>Model</i> in order to manage <i>Principal Application</i> actions.<br>
 * This is a <i>Singleton</i> class.
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class ControllerPrincipal {

    /**
     * An attribute representing ViewPrincipalApp.
     * */
    private ViewPrincipalApp viewPrincipalApp;

    /**
     * String representing a request in order to perform a related action<br>
     * when user click on a button i.e : settings button ....
     * */
    private String principalRequest;

    /**
     * An instance of ControllerPrincipal.
     * */
    private static ControllerPrincipal instance;

    /**
     * Default constructor.
     * */
    private ControllerPrincipal() {

    }

    /**
     * Get the unique instance of the ControllerPrincipal class.
     * @return instance : ControllerPrincipal
     * */
    public static ControllerPrincipal getInstance() {
        if (instance == null) {
            instance = new ControllerPrincipal();
        }
        return instance;
    }

    /**
     * Setter for principalRequest (String).
     * */
    private void setPrincipalRequest(String principalRequest) {
        this.principalRequest = principalRequest;
    }

    /**
     * Method used to take the request corresponding to user interaction.<br>
     * in Principal Application.
     *
     * @param request : String
     * */
    public void takePrincipalRequest(String request) {
        setPrincipalRequest(request);
        managePrincipalRequest();
    }

    /**
     * Method used to perform the request action according to principalRequest value.
     * */
    private void managePrincipalRequest(){
        switch(principalRequest){
            case PrincipalUtil.SETTING :
                answerSettingsRequest();
                System.out.println("Principal Settings");
                break;
            case PrincipalUtil.CHECK_IN_OUT:
                answerCheckInOutRequest();
                System.out.println("Principal CheckInOut");
                break;
            case PrincipalUtil.DEPARTMENT:
                answerDepartmentRequest();
                System.out.println("Principal Department");
                break;
            case PrincipalUtil.EMPLOYEE:
                answerEmployeeRequest();
                System.out.println("Principal Employee");
                break;
            case PrincipalUtil.COMPANY:
                answerCompany();
                System.out.println("Principal Company");
                break;
            case PrincipalUtil.ISSUES:
                answerIssues();
                System.out.println("Principal Issues");
                break;
            default:
                break;
        }
    }

    private void answerCompany(){

    }

    private void answerIssues(){
        showIssueView();
    }

    /**
     * Method called when user click on <i>Settings</i> button<br>
     * in order to answer a related action.
     * */
    private void answerSettingsRequest(){
        initAndShowSettingsView();
    }

    /**
     * Method called when user click on <i>Check in/out</i> button<br>
     * in order to answer a related action.
     * */
    private void answerCheckInOutRequest(){
        viewAddPointing = new ViewAddPointing();
        viewAddPointing.initAddPointing();
        viewAddPointing.setControllerPrincipal(this);
        viewAddPointing.showAddPointing();
    }

    /**
     * Method called when user click on <i>Department</i> button<br>
     * in order to answer a related action.
     * */
    private void answerDepartmentRequest(){
        viewDepartment = new ViewDepartment();
        viewDepartment.initialize();
        viewDepartment.showDepartmentView();
    }

    /**
     * Method called when user click on <i>Employee</i> button<br>
     * in order to answer a related action.
     * */
    private void answerEmployeeRequest(){
        viewPrincipalEmployee = new ViewPrincipalEmployee();
        viewPrincipalEmployee.setControllerPrincipal(this);
        viewPrincipalEmployee.initialize();
        viewPrincipalEmployee.showEmployeeView();

        viewPrincipalEmployee.handleAddButtonAction();
        viewPrincipalEmployee.handleDeleteAction();
        viewPrincipalEmployee.handleFilter();
        viewPrincipalEmployee.handleShowPointing();
        viewPrincipalEmployee.handleUpdateButtonAction();
        viewPrincipalEmployee.handleEmployeeDetail();

    }

    /**
     * Setter for viewPrincipalApp (ViewPrincipalApp)
     * */
    public void setViewPrincipal(ViewPrincipalApp viewPrincipalApp) {
        this.viewPrincipalApp = viewPrincipalApp;
    }

    /**
     * Method used to init and show the <i>Principal Application</i> interface.
     *
     * @param primaryStage : Stage
     * */
    public void initAndShowPrincipalView(Stage primaryStage) {
        PrincipalUtil.initPrincipalView(this);
        PrincipalUtil.showPrincipalView(primaryStage);
    }

    /*-----------------------EMPLOYEE---------------------------*/

    ViewPrincipalEmployee viewPrincipalEmployee;

    public void sendNewEmployeeToPointing(String employeeUuid) {

        if (server != null){
            new Thread(() -> {

                if (server.isConnected()){

                    server.sendMessageToClient(employeeUuid);
                }
            }).start();
        }else{
            saveEmployeeUuidNotSendToPointingApplication(employeeUuid);
        }


    }

    private void saveEmployeeUuidNotSendToPointingApplication(String employeeUuid){
        DataUtil.loadAndSaveData(employeeUuid,DataUtil.UUID_EMPLOYEE_NOT_SEND_PATH);
    }

    /**
     * Method use to send new employee not send to <i>Pointing Application</i>.
     * */
    public void sendEmployeeUuidToPointingApplication(){
        sendChangesToPointingApplication(DataUtil.UUID_EMPLOYEE_NOT_SEND_PATH);
    }

    /**
     * Method use to send changes which are not sent to <i>Pointing Application</i>.
     * */
    public void sendChangesToPointingApplication(String path){
        if (server != null){
            ArrayList<String> list = DataUtil.deserialize(path);

            if (list != null && !list.isEmpty()){
                if (server.isConnected()){
                    for (String s : list){
                        server.sendMessageToClient(s);
                    }

                    FileManager.clearFile(path);
                }
            }
        }
    }

    /**
     * Method use to send delete employee not send to <i>Pointing Application</i>.
     * */
    public void sendDeleteEmployeeToPointingApplication(){
        sendChangesToPointingApplication(DataUtil.DELETE_UUID_EMPLOYEE_NOT_SEND_PATH);
    }

    public void sendUpdateUuidToPointingApplication(ArrayList<String> listToSerialize) {
        if (server != null){

            new Thread(() -> {

                if (server.isConnected()){
                    server.sendMessageToClient(listToSerialize.toString());

                }
            }).start();
        }else{
            DataUtil.serialize(listToSerialize,DataUtil.DELETE_UUID_EMPLOYEE_NOT_SEND_PATH);
        }
    }

    /**
     * Method used to send Update employee to <i>Pointing Application</i> in order to save the changes.
     * */
    public void sendUpdateEmployeeToPointingApplication(Employee emp) {
        String employeeUuid = emp.getID() + " : " + emp.getName() + " " + emp.getSurname();

        sendNewEmployeeToPointing(employeeUuid);
    }


    /**
     * Method used to send Updated employee to <i>Pointing Application</i> in order to delete it.
     * */
    public void sendDeleteUuidToPointingApplication(String deteleString) {
        if (server != null){

            new Thread(() -> {

                if (server.isConnected()){
                    server.sendMessageToClient(deteleString);

                }
            }).start();
        }else{
            saveUpdateToDeleteInPointingApplication(deteleString);

        }
    }

    private void saveUpdateToDeleteInPointingApplication(String deteleString){
        DataUtil.loadAndSaveData(deteleString,DataUtil.UPDATE_UUID_EMPLOYEE_NOT_SEND_PATH);
    }

    private void sendOldValueOfEmployeeUpdate(){

        sendChangesToPointingApplication(DataUtil.UPDATE_UUID_EMPLOYEE_NOT_SEND_PATH);
        System.out.println("Old value");

    }



    /*-----------------------EMPLOYEE---------------------------*/





    /*-----------------------DEPARTMENT---------------------------*/

    private ViewDepartment viewDepartment;

    /*-----------------------DEPARTMENT---------------------------*/

    /*-----------------------SETTINGS---------------------------*/

    /**
     * Attribute for settingsView (SettingsView).
     * */
    private SettingsView settingsView;

    /**
     * Attribute for settingsModel (SettingsModel).
     * */
    private SettingsModel settingsModel;

    /**
     * String representing settings request.
     * */
    private String settingsRequest;

    /**
     * IP address.
     * */
    private String stringIP;

    /**
     * Port number (String).
     * */
    private String stringPort;

    /**
     * Port number (Integer).
     * */
    private int settingsPort;

    /**
     * A <i>Sever</i> used to establish connexion with <i>Pointing Application</i><br>
     * in order to exchange data through <i>Socket</i> using the <b><i>TCP</i></b> protocol.
     * */
    private Server server;


    /**
     * Setter for settingsRequest.
     * */
    private void setSettingsRequest(String settingsRequest) {
        this.settingsRequest = settingsRequest;
    }

    /**
     * Method used to take the request corresponding to user interaction.<br>
     * in Settings interface.
     *
     * @param request : String
     * */
    public void takeSettingsRequest(String request) {
        setSettingsRequest(request);
        manageSettingsRequest();
    }

    /**
     * Method used to perform the request action according to settingsRequest value.<br>
     * If settingsRequest is equal to <i>Open Connexion</i> connexion will be opened in order<br>
     * to connect to a <i>Client</i>.
     * */
    private void manageSettingsRequest() {

        switch (settingsRequest){
            case SettingsUtil.CANCEL :
                closeSettings();
                System.out.println("CANCEL");
                break;

            case SettingsUtil.OPEN_CONNEXION :

                stringIP = settingsView.getIP();
                stringPort = settingsView.getPort();
                settingsModel = new SettingsModel();

                if (!stringIP.isEmpty() && !stringPort.isEmpty()) {

                    if (isIPCorrect(stringIP)){
                        settingsModel.setIpAddress(stringIP);
                    }else{
                        System.err.println("Please enter IP address and Port !!!");
                        AlertMessage.setAlert(Alert.AlertType.WARNING,"IP Issue",null,"Please enter an valid IP address !!!");
                    }

                    try{
                        if (!stringPort.isEmpty()){

                            settingsPort = Integer.parseInt(stringPort);

                            settingsModel.setPort(settingsPort);

                            settingsView.fillTextArea(stringIP,stringPort);

                            settingsView.clearTextFields();

                            new Thread(() -> {
                                OpenConnexion();
                                if (server.isConnected()){

                                    saveSettingsInfo();

                                    System.out.println("Server Open the Connexion");

                                    server.receiveMessageFromClient();
                                    server.sendMessageToClient("Server receive your message");

                                    sendEmployeeUuidToPointingApplication();
                                    sendDeleteEmployeeToPointingApplication();
                                    sendOldValueOfEmployeeUpdate();

                                }
                            }).start();



                        }else{
                            throw new IllegalArgumentException("Port number is composite at least on four digits. Please try again !!!");
                        }
                    }catch (NumberFormatException e){
                        settingsView.clearTextFields();
                        System.err.println("Invalid Port Number. Port number should be composite at least on three digits !!!");
                        AlertMessage.setAlert(Alert.AlertType.WARNING,"Port Number Issue",null,"Invalid Port Number. Port number should be composite at least on four digits !!!");
                    }catch (IllegalArgumentException e){
                        settingsView.clearTextFields();
                        System.err.println(e.getMessage());
                        AlertMessage.setAlert(Alert.AlertType.WARNING,"Port Number Issue",null,e.getMessage());
                    }

                    System.out.println(settingsModel);

                }else {
                    settingsView.clearTextFields();
                    System.err.println("Please enter IP address and Port !!!");
                    AlertMessage.setAlert(Alert.AlertType.WARNING,"IP and Port Issue",null,"Please enter IP address and Port !!!");
                }

                //closeSettings();
                System.out.println("OPEN CONNEXION");
                break;

            default :
                break;
        }
    }

    /**
     * Method used to <i>Open Connexion</i>.
     * */
    private void OpenConnexion() {

        server = new Server(settingsModel);

    }

    /**
     * Method used to check if an <i>IP address</i> is a valid one.
     * @return true if IP address is valid, false otherwise.
     * */
    private boolean isIPCorrect(String ip) {

        if (ip.matches(SettingsUtil.IP_STRING_PATTERN) || ip.matches(SettingsUtil.IP_STRING_UP_PATTERN)){
            return true;
        }else if (ip.matches(SettingsUtil.IP_NUMBER_PATTERN)){
            return !ipStartWithZero(ip) && !ipStartWithDotAndNotEndWithDot(ip);
        }else {
            return false;
        }

    }

    /**
     * Method used to check if an <i>IP address</i> doesn't start or end with a dot.
     * @return true if IP address start or end with a dot, false otherwise.
     * */
    private boolean ipStartWithDotAndNotEndWithDot(String ip) {
        char[] list = ip.toCharArray();
        return String.valueOf(list[SettingsUtil.ZERO]).equals(SettingsUtil.IP_CANNOT_START_OR_END_WITH_DOT) ||
                String.valueOf(list[list.length-SettingsUtil.ONE]).equals(SettingsUtil.IP_CANNOT_START_OR_END_WITH_DOT);
    }

    /**
     * Method used to check if an <i>IP address</i> doesn't start with a zero.
     * @return true if IP address doesn't start with zero, false otherwise.
     * */
    private boolean ipStartWithZero(String ip) {
        return String.valueOf(ip.toCharArray()[SettingsUtil.ZERO]).equals(SettingsUtil.IP_CANNOT_START_WITH_ZERO);
    }

    /**
     * Setter for settingsView (SettingsView).
     * */
    public void setSettingsView(SettingsView settingsView) {
        this.settingsView = settingsView;
    }

    /**
     * Method used to close <i>Settings</i> interface.
     * */
    private void closeSettings(){
        SettingsUtil.settingStage.close();
    }


    /**
     * Method used to init and show <i>Settings</i> interface when user click<br>
     * on <i>Settings</i> button.
     * */
    public void initAndShowSettingsView(){
        SettingsUtil.initSettingsView(this);
        SettingsUtil.showSettingsView(SettingsUtil.settingStage);
        PrincipalUtil.addIcon(SettingsUtil.settingStage, PrincipalUtil.ICON_IMAGE_PATH);
    }

    /**
     * Method used to close connexion with <i>Pointing Application</i>.
     * */
    public void closeConnexion() {
        server.closeConnexion();
    }

    /**
     * Method used to check if <i>server</i> is null.
     * @return true if <i>server</i> is null, false otherwise.
     * */
    public boolean isConnexionOpen() {
        return server == null;

    }

    /**
     * Method used to <i>serialize</i> settings information when connexion<br>
     * is established with Pointing Application.
     * */
    private void saveSettingsInfo(){
        ArrayList<SettingsModel> listToSerialize = new ArrayList<>();

        ArrayList<SettingsModel> listSettings = DataUtil.deserialize(DataUtil.SETTING_PATH);

        if (listSettings != null && !listSettings.isEmpty()) {
            listToSerialize.addAll(listSettings);
        }
        listToSerialize.add(settingsModel);

        DataUtil.serialize(listToSerialize,DataUtil.SETTING_PATH);
    }


    /*-----------------------SETTINGS---------------------------*/



    /*-----------------------ADD POINTING---------------------------*/

    private ViewAddPointing viewAddPointing;
    private AddNewPointing addNewPointingModel;

    private String stringAddPointingRequest;

    private void setAddPointingRequest(String stringAddPointingRequest) {
        this.stringAddPointingRequest = stringAddPointingRequest;
    }

    public void takeAddPointingRequest(String request) {
        setAddPointingRequest(request);
        manageAddPointingRequest();
    }

    private void manageAddPointingRequest() {
        switch (stringAddPointingRequest){
            case PrincipalUtil.ADD_POINTING :
                answerAddNewPointing();
                System.out.println("Add Pointing");
                break;
            case PrincipalUtil.CLOSE_POINTING:

                ViewAddPointing.stage.close();
                System.out.println("Close Pointing");
                break;
            default:
                break;
        }
    }



    private void answerAddNewPointing() {
        addNewPointingModel = new AddNewPointing();

        String uuid = viewAddPointing.getUuidEmployee();
        int inHour = viewAddPointing.getInHour();
        int inMinute = viewAddPointing.getInMinute();
        int outHour = viewAddPointing.getOutHour();
        int outMinute = viewAddPointing.getOutMinute();

        if (uuid != null){
            addNewPointingModel.setUuidEmployee(uuid);

            if (isWorkingTimeValid(inHour,outHour)){
                addNewPointingModel.setInHour(inHour);
                addNewPointingModel.setInMinute(inMinute);
                addNewPointingModel.setOutHour(outHour);
                addNewPointingModel.setOutMinute(outMinute);

                System.out.println("New Pointing : " + addNewPointingModel.toString());
            }else{
                AlertMessage.setAlert(Alert.AlertType.ERROR,"Working Time Error",null,"Working time is not correct !!!");
            }

        }else{
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Error About Employee ID",null,"Employee ID cannot be null !!!");
        }

    }

    private boolean isWorkingTimeValid(int inHour, int outHour) {

        if (inHour > 15 && outHour <= 7) return false;
        if (inHour > 16 && outHour >= 20) return true;

        if (inHour <= 15) return inHour < outHour;
        else return false;

    }


    /*-----------------------ADD POINTING---------------------------*/


    /*-----------------------ISSUES---------------------------*/
    ViewIssue viewIssue;
    private void showIssueView() {
        viewIssue = new ViewIssue();
        viewIssue.initialize();
        viewIssue.setControllerPrincipal(this);
        viewIssue.showIssueView();
    }
    /*-----------------------ISSUES---------------------------*/


}
