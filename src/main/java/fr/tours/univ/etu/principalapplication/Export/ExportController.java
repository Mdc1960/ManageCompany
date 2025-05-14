package fr.tours.univ.etu.principalapplication.Export;

import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut.CheckInOutFirstModel;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ExportController {

    private ExportModel model;
    private ExportView view;

    private static ExportController controller;

    private String exportRequest;



    private void setExportRequest(String exportRequest) {
        this.exportRequest = exportRequest;
    }

    public void takeExportRequest(String exportRequest) {
        setExportRequest(exportRequest);
        manageExportRequest();
    }

    private void manageExportRequest() {
        switch (exportRequest) {
            case "Save":
                answerSaveAction();
                System.out.println("Save request");
                break;
            case "Cancel":
                ExportView.stage.close();
                System.out.println("Cancel request");
                break;
            default:
                break;
        }
    }

    private void answerSaveAction() {
        model = new ExportModel();
        model.setFileType(view.getFileType());
        try{
            model.setFileName(view.getFileName());
        }catch (IllegalArgumentException e){
            System.out.println("Error, " + e.getMessage());
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Export Error",null,e.getMessage());
        }
        switch (model.getFileType()){
            case ".ser":
                saveInSerFormat();
                System.out.println("Save file in .SER");
                break;
            case ".csv":
                saveInCsvFormat();
                System.out.println("Save file in .CSV");
                break;
            default:
                break;
        }
        view.clearTextField();
        System.err.println(model.toString());

    }

    private void saveInCsvFormat() {
        String path = "CompanyData" + File.separator + "ExportImportData" + File.separator +
                                    model.getFileName() + model.getFileType();
        System.out.println("Saved : " + path);


        TableView<CheckInOutFirstModel> tableView = ControllerPrincipal.getInstance().getCheckInOutVersionOneTableView();

        if (!tableView.getItems().isEmpty()){
            DataUtil.exportDataInCsvFormat(path,tableView);
            ExportView.stage.close();
        }else{
            ExportView.stage.close();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Export Issue",null,"You cannot export an empty checkInOutTableView");
        }

    }

    private void saveInSerFormat() {
        String path = "CompanyData" + File.separator + "ExportImportData" + File.separator +
                                    model.getFileName() + model.getFileType();
        System.out.println("Saved : " + path);

        ArrayList<CheckInOutFirstModel> list = DataUtil.deserialize(DataUtil.FIRST_CHECK_IN_OUT_PATH);
        if (!list.isEmpty()){
            DataUtil.serialize(list, path);
            ExportView.stage.close();
        }else{
            ExportView.stage.close();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Export Issue",null,"You cannot export an empty checkInOutTableView");
        }


    }

    private ExportController() {}
    public static ExportController getInstance() {
        if (controller == null) {
            controller = new ExportController();
        }
        return controller;
    }

    public void setModel(ExportModel model) {
        this.model = model;
    }
    public void setView(ExportView view) {
        this.view = view;
    }


}
