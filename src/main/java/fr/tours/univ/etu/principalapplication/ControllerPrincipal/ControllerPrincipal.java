package fr.tours.univ.etu.principalapplication.ControllerPrincipal;

import fr.tours.univ.etu.principalapplication.PrincipalUtility.SettingsUtil;
import fr.tours.univ.etu.principalapplication.Settings.SettingsModel;
import fr.tours.univ.etu.principalapplication.Settings.SettingsView;
import javafx.stage.Stage;

public class ControllerPrincipal {

    private SettingsView settingsView;
    private SettingsModel settingsModel;
    private Stage settingStage;
    private String settingsRequest;


    private static ControllerPrincipal instance;
    private ControllerPrincipal() {

    }

    public static ControllerPrincipal getInstance() {
        if (instance == null) {
            instance = new ControllerPrincipal();
        }
        return instance;
    }

    private void setSettingsRequest(String settingsRequest) {
        this.settingsRequest = settingsRequest;
    }

    public void takeRequest(String request) {
        setSettingsRequest(request);
        manageRequest();
    }

    private void manageRequest() {
        switch (settingsRequest){
            case SettingsUtil.CANCEL :
                System.out.println("CANCEL");
                break;

            case SettingsUtil.OPEN_CONNEXION :
                System.out.println("OPEN CONNEXION");
                break;

            default :
                break;
        }
    }

    public void setSettingsView(SettingsView settingsView) {
        this.settingsView = settingsView;
    }


    public void initAndShowSettingsView(){
        settingStage = new Stage();
        SettingsUtil.initSettingsView(this);
        SettingsUtil.showSettingsView(settingStage);
    }
}
