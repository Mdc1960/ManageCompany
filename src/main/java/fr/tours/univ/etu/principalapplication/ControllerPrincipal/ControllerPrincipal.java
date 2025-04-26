package fr.tours.univ.etu.principalapplication.ControllerPrincipal;

import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.SettingsUtil;
import fr.tours.univ.etu.principalapplication.Server.Server;
import fr.tours.univ.etu.principalapplication.Settings.SettingsModel;
import fr.tours.univ.etu.principalapplication.Settings.SettingsView;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewPrincipalApp;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class ControllerPrincipal {

    private ViewPrincipalApp viewPrincipalApp;
    private String principalRequest;

    private static ControllerPrincipal instance;
    private ControllerPrincipal() {

    }

    public static ControllerPrincipal getInstance() {
        if (instance == null) {
            instance = new ControllerPrincipal();
        }
        return instance;
    }

    private void setPrincipalRequest(String principalRequest) {
        this.principalRequest = principalRequest;
    }

    public void takePrincipalRequest(String request) {
        setPrincipalRequest(request);
        managePrincipalRequest();
    }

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
            default:
                break;
        }
    }

    private void answerSettingsRequest(){
        initAndShowSettingsView();
    }
    private void answerCheckInOutRequest(){

    }
    private void answerDepartmentRequest(){}
    private void answerEmployeeRequest(){}


    public void setViewPrincipal(ViewPrincipalApp viewPrincipalApp) {
        this.viewPrincipalApp = viewPrincipalApp;
    }

    public void initAndShowPrincipalView(Stage primaryStage) {
        PrincipalUtil.initPrincipalView(this);
        PrincipalUtil.showPrincipalView(primaryStage);
    }


    /*-----------------------SETTINGS---------------------------*/

    private SettingsView settingsView;
    private SettingsModel settingsModel;

    private String settingsRequest;
    private String stringIP;
    private String stringPort;
    private int settingsPort;

    private Server server;




    private void setSettingsRequest(String settingsRequest) {
        this.settingsRequest = settingsRequest;
    }

    public void takeRequest(String request) {
        setSettingsRequest(request);
        manageSettingsRequest();
    }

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

    private void OpenConnexion() {

        server = new Server(settingsModel);

    }


    private boolean isIPCorrect(String ip) {

        if (ip.matches(SettingsUtil.IP_STRING_PATTERN) || ip.matches(SettingsUtil.IP_STRING_UP_PATTERN)){
            return true;
        }else if (ip.matches(SettingsUtil.IP_NUMBER_PATTERN)){
            return !ipStartWithZero(ip) && !ipStartWithDotAndNotEndWithDot(ip);
        }else {
            return false;
        }

    }

    private boolean ipStartWithDotAndNotEndWithDot(String ip) {
        char[] list = ip.toCharArray();
        return String.valueOf(list[SettingsUtil.ZERO]).equals(SettingsUtil.IP_CANNOT_START_OR_END_WITH_DOT) ||
                String.valueOf(list[list.length-SettingsUtil.ONE]).equals(SettingsUtil.IP_CANNOT_START_OR_END_WITH_DOT);
    }

    private boolean ipStartWithZero(String ip) {
        return String.valueOf(ip.toCharArray()[SettingsUtil.ZERO]).equals(SettingsUtil.IP_CANNOT_START_WITH_ZERO);
    }


    public void setSettingsView(SettingsView settingsView) {
        this.settingsView = settingsView;
    }

    private void closeSettings(){
        SettingsUtil.settingStage.close();
    }


    public void initAndShowSettingsView(){
        SettingsUtil.initSettingsView(this);
        SettingsUtil.showSettingsView(SettingsUtil.settingStage);
        PrincipalUtil.addIcon(SettingsUtil.settingStage, PrincipalUtil.ICON_IMAGE_PATH);
    }

    public void closeConnexion() {
        server.closeConnexion();
    }

    public boolean isConnexionOpen() {
        return server == null;

    }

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


}
