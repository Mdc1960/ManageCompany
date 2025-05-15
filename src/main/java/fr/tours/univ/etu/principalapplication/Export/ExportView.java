package fr.tours.univ.etu.principalapplication.Export;

import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ExportView {

    private ExportController exportController;

    private VBox vBox;
    private HBox hBoxTitle;
    private HBox hBoxButton;
    private HBox hBoxTextField;
    private HBox hBoxForInternalOrExternal;
    private HBox hBoxChoiceBox;
    private ComboBox<String> comboBoxForInternalOrExternal;
    private TextField fileName;
    private ChoiceBox<String> choiceBoxFileType;
    private Label labelTitle;

    private Button cancel;
    private Button save;


    public static final Stage stage = new Stage();
    public static final Stage importStage = new Stage();

    private static final ObservableList<String> choiceObservableList = FXCollections.observableArrayList();


    public void initialize() {
        initContents();
        initSaveButton();
        initCancelButton();
        setCancelOnAction();
        initLabelTitle("Export Data");
        fillHBoxButton();
        fillChoiceBox();
        fillHBoxForInternalOrExternal();
        fillHBoxTitle();
        fillHBoxChoiceBox();
        fillHBoxTextField();
        fillVBox();
        fillComboBox("Internal Export","External Export");
        setComboBoxForInternalOrExternalSelectItem();
    }

    private void initContents(){
        vBox = new VBox();
        hBoxButton = new HBox();
        hBoxTitle = new HBox();
        hBoxTextField = new HBox();
        hBoxChoiceBox = new HBox();
        hBoxForInternalOrExternal = new HBox();
        fileName = new TextField();
        fileName.setPromptText("i.e : FileName ; name");
        choiceBoxFileType = new ChoiceBox<>();
        comboBoxForInternalOrExternal = new ComboBox<>();

        fileName.setFocusTraversable(false);
        choiceBoxFileType.setFocusTraversable(false);

    }

    private void initLabelTitle(String title){
        labelTitle = new Label(title);
    }

    private void initSaveButton(){
        save = new Button("Save",PrincipalUtil.getImageView(PrincipalUtil.SAVE_IMAGE_PATHS));
        save.setFocusTraversable(false);
        save.setOnAction(e -> {
            exportController.takeExportRequest("Save");
        });
    }

    private void initCancelButton(){
        cancel = new Button("Cancel", PrincipalUtil.getImageView(PrincipalUtil.LOCK_IMAGE_PATHS));
        cancel.setFocusTraversable(false);

    }

    private void setCancelOnAction(){
        cancel.setOnAction(e -> {
            exportController.takeExportRequest("Cancel");
        });
    }

    private void fillHBoxForInternalOrExternal(){
        hBoxForInternalOrExternal.getChildren().add(comboBoxForInternalOrExternal);
        hBoxForInternalOrExternal.setAlignment(Pos.CENTER);
        hBoxForInternalOrExternal.setSpacing(10);
    }

    private void fillHBoxTextField(){
        hBoxTextField.getChildren().add(fileName);
        hBoxTextField.setAlignment(Pos.CENTER);
        hBoxTextField.setSpacing(10);

    }

    private void fillHBoxChoiceBox(){

        hBoxChoiceBox.getChildren().add(choiceBoxFileType);
        hBoxChoiceBox.setAlignment(Pos.CENTER);
        hBoxChoiceBox.setSpacing(10);
    }

    private void fillHBoxTitle(){
        hBoxTitle.getChildren().add(labelTitle);
        hBoxTitle.setAlignment(Pos.CENTER);
        hBoxTitle.setSpacing(10);
    }

    private void fillHBoxButton() {
        hBoxButton.getChildren().addAll(cancel, save);
        hBoxButton.setSpacing(65);
        hBoxButton.setAlignment(Pos.CENTER);

        cancel.setCursor(Cursor.HAND);
        save.setCursor(Cursor.HAND);

        cancel.setContentDisplay(ContentDisplay.LEFT);
        save.setContentDisplay(ContentDisplay.LEFT);

        cancel.setPrefWidth(85);
        save.setPrefWidth(85);

        cancel.setPrefHeight(20);
        save.setPrefHeight(20);

        cancel.setAlignment(Pos.TOP_LEFT);
        save.setAlignment(Pos.TOP_LEFT);
    }

    private void fillChoiceBox() {
        String csv = ".csv";
        String ser = ".ser";
        if (!choiceObservableList.contains(csv) && !choiceObservableList.contains(ser)) {
            choiceObservableList.addAll(
                    ser,
                    csv
            );
        }

        choiceBoxFileType.setCursor(Cursor.HAND);
        choiceBoxFileType.setValue(choiceObservableList.getFirst());
        choiceBoxFileType.setItems(choiceObservableList);
    }

    private void fillComboBox(String internal,String external){

        if (!comboBoxForInternalOrExternal.getItems().contains(internal) && !comboBoxForInternalOrExternal.getItems().contains(external)) {
            comboBoxForInternalOrExternal.getItems().addAll(internal, external);
        }

        comboBoxForInternalOrExternal.setCursor(Cursor.HAND);


    }

    private void setComboBoxForInternalOrExternalSelectItem(){
        comboBoxForInternalOrExternal.setValue(comboBoxForInternalOrExternal.getItems().getFirst());
    }

    private void fillVBox(){
        vBox.getChildren().addAll(
                hBoxTitle,
                hBoxTextField,
                hBoxChoiceBox,
                hBoxForInternalOrExternal,
                hBoxButton
        );
        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(15);
    }

    public void setExportController(ExportController exportController){
        this.exportController = exportController;
    }


    public String getFileName(){
        return fileName.getText();
    }

    public String getFileType(){
        return choiceBoxFileType.getSelectionModel().getSelectedItem();
    }

    public void showExportView(){
        Scene scene = new Scene(vBox);
        stage.setScene(scene);
        stage.setTitle("Export");
        stage.setResizable(false);
        stage.setWidth(300);
        stage.setHeight(250);
        stage.show();
    }

    public void clearTextField() {
        fileName.clear();
        choiceBoxFileType.setValue(choiceObservableList.getFirst());
    }

    public String getComboBoxValue() {
        return comboBoxForInternalOrExternal.getSelectionModel().getSelectedItem();
    }


    /*--------------------------------------------IMPORT_DATA_SECTION--------------------------------------------*/



    public void initImportDataView(){
        initContents();
        changeButtonToImportButton();
        initCancelButton();
        setImportCancelOnAction();
        initLabelTitle("Import Data");
        fillHBoxButton();
        fillChoiceBox();
        fillHBoxForInternalOrExternal();
        fillHBoxTitle();
        fillHBoxChoiceBox();
        fillHBoxTextField();
        fillVBox();
        fillComboBox("Internal Import","External Import");
        bindComboBoxWithTextFieldAndChoiceBox();
        setDisableTextField();
        clearFirstComboBoxValue();

    }

    private void changeButtonToImportButton(){
        save = new Button("Import",PrincipalUtil.getImageView(PrincipalUtil.IMPORT_IMAGE_PATHS));
        save.setOnAction(e -> {
            exportController.takeExportRequest("Import");
        });
    }

    private void setImportCancelOnAction(){
        cancel.setOnAction(e -> {
            exportController.takeExportRequest("Cancel Import");
        });
    }

    public void showImportView() {
        Scene scene = new Scene(vBox);
        importStage.setScene(scene);
        importStage.setTitle("Import");
        importStage.setResizable(false);
        importStage.setWidth(300);
        importStage.setHeight(250);
        importStage.show();
    }

    public void bindComboBoxWithTextFieldAndChoiceBox(){
        comboBoxForInternalOrExternal.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (newValue.equals(comboBoxForInternalOrExternal.getItems().getFirst())){
                    fileName.clear();
                    fileName.setDisable(true);
                    choiceBoxFileType.setDisable(true);
                    clearHBoxFileName();
                    clearHBoxChoiceBox();
                }
            }
        });


    }



    private void clearHBoxFileName(){
        hBoxTextField.getChildren().clear();
    }
    private void clearHBoxChoiceBox(){
        hBoxChoiceBox.getChildren().clear();
    }

    private void clearFirstComboBoxValue(){
        comboBoxForInternalOrExternal.getItems().removeFirst();
    }


    private void setDisableTextField(){
        fileName.clear();
        fileName.setDisable(true);
        choiceBoxFileType.setDisable(true);
    }


    /*--------------------------------------------IMPORT_DATA_SECTION--------------------------------------------*/
}
