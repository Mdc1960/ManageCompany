package fr.tours.univ.etu.principalapplication.Controller.ExportController;

import fr.tours.univ.etu.principalapplication.Model.Export.ExportModel;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import fr.tours.univ.etu.principalapplication.View.ExportView.ViewExport;
import fr.tours.univ.etu.principalapplication.View.ExternalExportView.ViewExternalExport;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.UUID;

/**
 * ExportController class representing a controller for <i>ExportView</i>.<br>
 * This class will manage all import and export data.<br>
 * <i>ExportController</i> is a {@code Singleton} class.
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
public class ExportController {

    /**
     * An instance of <i>ExportModel</i>.
     * */
    private ExportModel model;

    /**
     * An instance of <i>ExportView</i>.
     * */
    private ViewExport view;

    /**
     * An instance of <i>ExternalExportView</i>.
     * */
    private ViewExternalExport externalExportView;

    /**
     * An instance of <i>ExportController</i>.
     * */
    private static ExportController controller;

    /**
     * Export request.
     * */
    private String exportRequest;

    /**
     * Default constructor.
     * */
    private ExportController() {}

    /**
     * Getter for controller.
     * @return {@code controller} : ExportController
     * */
    public static ExportController getInstance() {
        if (controller == null) {
            controller = new ExportController();
        }
        return controller;
    }

    /**
     * Setter for model.
     * @param model : ExportModel
     * */
    public void setModel(ExportModel model) {
        this.model = model;
    }

    /**
     * Setter for view.
     * @param view : ExportView
     * */
    public void setView(ViewExport view) {
        this.view = view;
    }


    /**
     * Setter for export request.
     * @param exportRequest : String
     * */
    private void setExportRequest(String exportRequest) {
        this.exportRequest = exportRequest;
    }

    /**
     * Method used to take export request and manage a related task.
     * @param exportRequest : String
     * */
    public void takeExportRequest(String exportRequest) {
        setExportRequest(exportRequest);
        manageExportRequest();
    }

    /**
     * Method used to manage export request.
     * */
    private void manageExportRequest() {
        switch (exportRequest) {
            case PrincipalViewUtil.SAVE_EXPORT_DATA:
                answerSaveAction();
                System.out.println("Save request");
                break;
            case PrincipalViewUtil.CANCEL_EXPORT_DATA:
                ViewExport.stage.close();
                System.out.println("Cancel request");
                break;
            case PrincipalViewUtil.IMPORT_DATA:
                answerImportAction();
                System.out.println("Import request");
                break;
            case PrincipalViewUtil.CANCEL_IMPORT_DATA:
                ViewExport.importStage.close();
                System.out.println("Cancel Import request");
                break;
            default:
                break;
        }
    }

    /**
     * Method used to import data from a file.
     * */
    private void answerImportAction(){
        String internalOrExternal = view.getComboBoxValue();
        if (internalOrExternal != null && !internalOrExternal.isEmpty()) {

            answerExternalImport();

            System.out.println("Value ?:? " + internalOrExternal);
        }else{
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Import Error",null,"You have to select an import option !!!");
        }

    }

    /**
     * Method called when user click on import button in <i>ExportView</i> in order<br>
     * to import data.
     * */
    private void answerExternalImport(){
        externalExportView = new ViewExternalExport();
        Stage stage = new Stage();

        File externalFile = externalExportView.getFileChooser().showOpenDialog(stage);

        if (externalFile != null) {
            System.out.println("External Import File : " + externalFile.getAbsolutePath());
            System.out.println("External Import File Path : " + externalFile.getPath());

            ArrayList<String> list = DataUtil.readImportData(externalFile.getAbsolutePath());


            for (String s : list) {
                if (!s.equals(list.getFirst())){

                    String[] splitList = s.split(",");

                    CheckInOutModel checkInOutFirstModel = new CheckInOutModel();

                    checkInOutFirstModel.setEmployeeId(UUID.fromString(splitList[0]));
                    checkInOutFirstModel.setEmployeeFullName(splitList[1]);
                    checkInOutFirstModel.setDayPointing(splitList[2]);
                    checkInOutFirstModel.setCheckIn(splitList[3]);
                    checkInOutFirstModel.setCheckOut(splitList[4]);

                    DataUtil.loadAndSaveData(checkInOutFirstModel,DataUtil.CHECK_IN_OUT_PATH);

                }

            }

            ControllerPrincipal.getInstance().fireFirstVersionCheckInOut();

        }
    }

    /**
     * Method called when user click on save button in <i>ExportView</i> in order<br>
     * to export data.
     * */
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
        if (!model.getFileName().isEmpty() && model.getFileName().matches(PrincipalViewUtil.EXPORT_FILE_NAME_STRING_PATTERN)) {
            switch (internalOrExternal) {
                case PrincipalViewUtil.INTERNAL_EXPORT_DATA:
                    switch (model.getFileType()){
                        case PrincipalViewUtil.SER_FORMAT_DATA:
                            saveInSerFormat();
                            System.out.println("Save file in .SER");
                            break;
                        case PrincipalViewUtil.CSV_FORMAT_DATA:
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
                case PrincipalViewUtil.EXTERNAL_EXPORT_DATA:
                    manageExternalExport(model.getFileName() + PrincipalViewUtil.CSV_FORMAT_DATA);
                    System.out.println("External Export");
                    break;
                default:
                    break;
            }

        }

        view.clearTextField();
        System.err.println(model.toString());

    }

    /**
     * Method used to export data into external file.
     * @param name : String
     * */
    private void manageExternalExport(String name) {
        externalExportView = new ViewExternalExport(name);
        Stage stage = new Stage();

        File externalFile = externalExportView.getFileChooser().showSaveDialog(stage);

        if (externalFile != null) {
            System.out.println("External Export File : " + externalFile.getAbsolutePath());
            System.out.println("External Export File Path : " + externalFile.getPath());

            saveInCsvFormat(externalFile.getAbsolutePath());

        }

    }

    /**
     * Save data into {@code .csv} file.
     * @param path : String
     * */
    private void saveInCsvFormat(String path) {

        System.out.println("Saved : " + path);


        TableView<CheckInOutModel> tableView = ControllerPrincipal.getInstance().getCheckInOutTableView();

        if (!tableView.getItems().isEmpty()){
            DataUtil.exportDataInCsvFormat(path,tableView);
            ViewExport.stage.close();
        }else{
            ViewExport.stage.close();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Export Issue",null,"You cannot export an empty checkInOutTableView");
        }

    }

    /**
     * Save data into {@code .ser} file.
     * */
    private void saveInSerFormat() {
        String path = "CompanyData" + File.separator + "ExportImportData" + File.separator +
                                    model.getFileName() + model.getFileType();
        System.out.println("Saved : " + path);

        ArrayList<CheckInOutModel> list = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);
        if (!list.isEmpty()){
            DataUtil.serialize(list, path);
            ViewExport.stage.close();
        }else{
            ViewExport.stage.close();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Export Issue",null,"You cannot export an empty checkInOutTableView");
        }


    }


    /**
     * Method used to hide some items in <i>Export view</i> interface.(HBox for name textField and choiceBox).
     * */
    public void exportBindComboBoxWithTextFieldAndChoiceBox() {

        view.getComboBoxForInternalOrExternal().valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (newValue.equals(view.getComboBoxForInternalOrExternal().getItems().getFirst()) ||
                        newValue.equals(view.getComboBoxForInternalOrExternal().getItems().getLast())){
                    view.setDisableTextField(false);
                }

            }
        });

    }

    /**
     * Method used to hide some items in <i>Import view</i> interface.(HBox for name textField and choiceBox).
     * */
    public void importBindComboBoxWithTextFieldAndChoiceBox() {
        view.getComboBoxForInternalOrExternal().valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (newValue.equals(view.getComboBoxForInternalOrExternal().getItems().getFirst())){
                    view.setDisableTextField(true);
                    view.clearHBoxFileName();
                    view.clearHBoxChoiceBox();
                }
            }
        });
    }
}
