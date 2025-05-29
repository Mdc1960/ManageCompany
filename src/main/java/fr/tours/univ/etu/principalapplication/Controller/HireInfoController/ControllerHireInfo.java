package fr.tours.univ.etu.principalapplication.Controller.HireInfoController;

import fr.tours.univ.etu.principalapplication.View.HireInfoView.ViewHireInfo;

public class ControllerHireInfo {

    private ViewHireInfo viewHireInfo;

    private String hireRequest;

    private static ControllerHireInfo instance;
    private ControllerHireInfo() {}

    public static ControllerHireInfo getInstance() {
        if (instance == null) {
            instance = new ControllerHireInfo();
        }
        return instance;
    }

    private void setHireRequest(String hireRequest) {
        this.hireRequest = hireRequest;
    }

    public void setViewHireInfo(ViewHireInfo viewHireInfo) {
        this.viewHireInfo = viewHireInfo;
    }

    public void takeHireRequest(String hireRequest) {
        setHireRequest(hireRequest);
        manageHireRequest();
    }

    private void manageHireRequest() {
        switch (hireRequest){
            case "Save":
                saveHireInfo();
                System.out.println("Hire Info saved");
                break;
            case "Close":
                viewHireInfo.closeStage();
                System.out.println("Hire Info closed");
                break;
            default:
                break;
        }
    }

    private void saveHireInfo() {
    }

}
