package fr.tours.univ.etu.principalapplication.Export;

import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut.CheckInOutFirstModel;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class ExportController {

    private ExportModel model;
    private ExportView view;
    private ExternalExportView externalExportView;

    private static ExportController controller;

    private String exportRequest;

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
            case "Import":
                answerImportAction();
                System.out.println("Import request");
                break;
            case "Cancel Import":
                ExportView.importStage.close();
                System.out.println("Cancel Import request");
                break;
            default:
                break;
        }
    }

    private void answerImportAction(){
        String internalOrExternal = view.getComboBoxValue();

        switch (internalOrExternal) {
            case "Internal Import":
                answerInternalImport();
                System.out.println("Internal Import request");
                break;
            case "External Import":
                answerExternalImport();
                System.out.println("External Import request");
                break;
            default:
                break;
        }
        System.out.println("Value ?:? " + internalOrExternal);
    }

    private void answerInternalImport(){

    }

    private void answerExternalImport(){
        externalExportView = new ExternalExportView();
        Stage stage = new Stage();

        File externalFile = externalExportView.getFileChooser().showOpenDialog(stage);

        if (externalFile != null) {
            System.out.println("External Import File : " + externalFile.getAbsolutePath());
            System.out.println("External Import File Path : " + externalFile.getPath());

            ArrayList<String> list = DataUtil.readImportData(externalFile.getAbsolutePath());

            System.err.println("List : " + list.getFirst());

            for (String s : list) {
                if (!s.equals(list.getFirst())){
                    System.err.println("List Item : " + s);

                    String[] splitList = s.split(",");

                    CheckInOutFirstModel checkInOutFirstModel = new CheckInOutFirstModel();

                    checkInOutFirstModel.setEmployeeId(UUID.fromString(splitList[0]));
                    checkInOutFirstModel.setEmployeeFullName(splitList[1]);
                    checkInOutFirstModel.setDayPointing(splitList[2]);
                    checkInOutFirstModel.setCheckIn(splitList[3]);
                    checkInOutFirstModel.setCheckOut(splitList[4]);

                    System.out.println("New Import CheckInOut : " + checkInOutFirstModel);

                    DataUtil.loadAndSaveData(checkInOutFirstModel,DataUtil.FIRST_CHECK_IN_OUT_PATH);

                }

            }

            ControllerPrincipal.getInstance().fireFirstVersionCheckInOut();

        }
    }

    private void answerSaveAction() {
        model = new ExportModel();
        model.setFileType(view.getFileType());
        String internalOrExternal = view.getComboBoxValue();
        try{
            model.setFileName(view.getFileName());
        }catch (IllegalArgumentException e){
            System.out.println("Error, " + e.getMessage());
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Export Error",null,e.getMessage());
        }
        if (!model.getFileName().isEmpty() && model.getFileName().matches(PrincipalUtil.EXPORT_FILE_NAME_STRING_PATTERN)) {
            switch (internalOrExternal) {
                case "Internal Export":
                    switch (model.getFileType()){
                        case ".ser":
                            saveInSerFormat();
                            System.out.println("Save file in .SER");
                            break;
                        case ".csv":
                            String path = "CompanyData" + File.separator + "ExportImportData" + File.separator +
                                    model.getFileName() + model.getFileType();
                            saveInCsvFormat(path);
                            System.out.println("Save file in .CSV");
                            break;
                        default:
                            break;
                    }
                    System.out.println("Internal Export");
                    break;
                case "External Export":
                    manageExternalExport(model.getFileName() + ".csv");
                    System.out.println("External Export");
                    break;
                default:
                    break;
            }

        }

        view.clearTextField();
        System.err.println(model.toString());

    }

    private void manageExternalExport(String name) {
        externalExportView = new ExternalExportView(name);
        Stage stage = new Stage();

        File externalFile = externalExportView.getFileChooser().showSaveDialog(stage);

        if (externalFile != null) {
            System.out.println("External Export File : " + externalFile.getAbsolutePath());
            System.out.println("External Export File Path : " + externalFile.getPath());

            saveInCsvFormat(externalFile.getAbsolutePath());

        }

    }

    private void saveInCsvFormat(String path) {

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




}
