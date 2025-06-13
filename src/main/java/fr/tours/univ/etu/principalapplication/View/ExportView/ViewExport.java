package fr.tours.univ.etu.principalapplication.View.ExportView;

import fr.tours.univ.etu.principalapplication.Controller.ExportController.ExportController;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * ExportView class used to show <i>export and import</i> data interface.
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class ViewExport {

    /**
     * Attribute representing an instance of <i>ExportController</i>.
     * */
    private ExportController exportController;

    /**
     * VBox representing a root layout.
     * */
    private VBox vBox;

    /**
     * HBox for the title label.
     * */
    private HBox hBoxTitle;

    /**
     * HBox for buttons i.e : <i>cancel</i>, <i>save</i>.
     * */
    private HBox hBoxButton;

    /**
     * HBox for file name textField.
     * */
    private HBox hBoxTextField;

    /**
     * HBox for internal or external comboBox.
     * */
    private HBox hBoxForInternalOrExternal;

    /**
     * HBox for choiceBox.
     * */
    private HBox hBoxChoiceBox;

    /**
     * ComboBox for internal or external import or export.
     * */
    private ComboBox<String> comboBoxForInternalOrExternal;

    /**
     * TextField for file name.
     * */
    private TextField fileName;

    /**
     * ChoiceBox for file type.
     * */
    private ChoiceBox<String> choiceBoxFileType;

    /**
     * Label for title.
     * */
    private Label labelTitle;

    /**
     * Button to close <i>ExportView</i> interface.
     * */
    private Button cancel;

    /**
     * Button to export or import data.
     * */
    private Button save;

    /**
     * Stage used to show <i>ExportView</i>.
     * */
    public static final Stage stage = new Stage();

    /**
     * Stage used to show <i>ImportView</i>.
     * */
    public static final Stage importStage = new Stage();

    /**
     * ObservableList for choiceBox.
     * */
    private static final ObservableList<String> choiceObservableList = FXCollections.observableArrayList();

    /**
     * A static final <i>integer</i> representing spacing between <br>
     * HBoxForInternalExternal. (<code>hBoxForInternalExternal</code>)
     * */
    private static final int hBoxForInternalExternalSpacing = 10;

    /**
     * A static final <i>integer</i> representing spacing between <br>
     * HBoxTextField. (<code>hBoxTextFieldSpacing</code>)
     * */
    private static final int hBoxTextFieldSpacing = 10;

    /**
     * A static final <i>integer</i> representing spacing between <br>
     * HBoxTitle. (<code>hBoxTitledSpacing</code>)
     * */
    private static final int hBoxTitledSpacing = 10;

    /**
     * A static final <i>integer</i> representing spacing between <br>
     * HBoxChoice. (<code>hBoxChoiceSpacing</code>)
     * */
    private static final int hBoxChoiceSpacing = 10;

    /**
     * A static final <i>integer</i> representing spacing between <br>
     * VBox contents. (<code>vBoxSpacing</code>)
     * */
    private static final int vBoxSpacing = 15;

    /**
     * A static final <i>integer</i> representing spacing between <br>
     * HBoxButton contents. (<code>hBoxButtonSpacing</code>)
     * */
    private static final int hBoxButtonSpacing = 65;

    /**
     * A static final <i>integer</i> representing Button Width (<code>buttonWidth</code>).
     * */
    private static final int buttonWidth = 85;

    /**
     * A static final <i>integer</i> representing Button Height (<code>buttonHeight</code>).
     * */
    private static final int buttonHeight = 20;

    /**
     * A static final <i>integer</i> representing export stage Height (<code>exportStageHeight</code>).
     * */
    private static final int exportStageHeight = 250;

    /**
     * A static final <i>integer</i> representing export stage Width (<code>exportStageHeight</code>).
     * */
    private static final int exportStageWidth = 300;

    /**
     * A static final <i>integer</i> representing import stage Height (<code>importStageHeight</code>).
     * */
    private static final int importStageHeight = 250;

    /**
     * A static final <i>integer</i> representing import stage Width (<code>importStageWidth</code>).
     * */
    private static final int importStageWidth = 300;

    /**
     * Method used to initialize <i>ExportView</i> interface.
     * */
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
        setDisableTextField(true);
        exportBinComboBoxWithTextFieldAndChoiceBox();
    }

    /**
     * Method used to initialize all contents in <i>ExportView</i> interface.
     * */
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

    /**
     * Method used to init title label.
     * @param title : String
     * */
    private void initLabelTitle(String title){
        labelTitle = new Label(title);
    }

    /**
     * Method used to init <i>save</i> button.
     * */
    private void initSaveButton(){
        save = new Button("Save", PrincipalViewUtil.getImageView(PrincipalViewUtil.SAVE_IMAGE_PATHS));
        save.setFocusTraversable(false);
        save.setOnAction(e -> {
            exportController.takeExportRequest("Save");
        });
    }

    /**
     * Method used to init <i>cancel</i> button.
     * */
    private void initCancelButton(){
        cancel = new Button("Cancel", PrincipalViewUtil.getImageView(PrincipalViewUtil.LOCK_IMAGE_PATHS));
        cancel.setFocusTraversable(false);

    }

    /**
     * Method used to set on action <i>cancel</i> button.
     * */
    private void setCancelOnAction(){
        cancel.setOnAction(e -> {
            exportController.takeExportRequest("Cancel");
        });
    }

    /**
     * Method used to fill <code>hBoxForInternalOrExternal</code> (HBox) with <code>comboBoxForInternalOrExternal</code> (ComboBox).
     * */
    private void fillHBoxForInternalOrExternal(){
        hBoxForInternalOrExternal.getChildren().add(comboBoxForInternalOrExternal);
        hBoxForInternalOrExternal.setAlignment(Pos.CENTER);
        hBoxForInternalOrExternal.setSpacing(hBoxForInternalExternalSpacing);
    }

    /**
     * Method used to fill <code>hBoxTextField</code> (HBox) with <code>fileName</code> (TextField).
     * */
    private void fillHBoxTextField(){
        hBoxTextField.getChildren().add(fileName);
        hBoxTextField.setAlignment(Pos.CENTER);
        hBoxTextField.setSpacing(hBoxTextFieldSpacing);

    }

    /**
     * Method used to fill <code>hBoxChoiceBox</code> (HBox) with <code>choiceBoxFileType</code> (ChoiceBox).
     * */
    private void fillHBoxChoiceBox(){

        hBoxChoiceBox.getChildren().add(choiceBoxFileType);
        hBoxChoiceBox.setAlignment(Pos.CENTER);
        hBoxChoiceBox.setSpacing(hBoxChoiceSpacing);
    }

    /**
     * Method used to fill <code>hBoxTitle</code> (HBox) with <code>labelTitle</code> (Label).
     * */
    private void fillHBoxTitle(){
        hBoxTitle.getChildren().add(labelTitle);
        hBoxTitle.setAlignment(Pos.CENTER);
        hBoxTitle.setSpacing(hBoxTitledSpacing);
    }

    /**
     * Method used to fill <code>hBoxButton</code> (HBox) with <code>cancel</code>, <code>save</code> buttons.
     * */
    private void fillHBoxButton() {
        hBoxButton.getChildren().addAll(cancel, save);
        hBoxButton.setSpacing(hBoxButtonSpacing);
        hBoxButton.setAlignment(Pos.CENTER);

        cancel.setCursor(Cursor.HAND);
        save.setCursor(Cursor.HAND);

        cancel.setContentDisplay(ContentDisplay.LEFT);
        save.setContentDisplay(ContentDisplay.LEFT);

        cancel.setPrefWidth(buttonWidth);
        save.setPrefWidth(buttonWidth);

        cancel.setPrefHeight(buttonHeight);
        save.setPrefHeight(buttonHeight);

        cancel.setAlignment(Pos.TOP_LEFT);
        save.setAlignment(Pos.TOP_LEFT);
    }

    /**
     * Method used to add items into choiceBox.
     * */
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

    /**
     * Method used to add items into comboBox.
     * @param internal : String
     * @param external : String
     * */
    private void fillComboBox(String internal,String external){

        if (!comboBoxForInternalOrExternal.getItems().contains(internal) && !comboBoxForInternalOrExternal.getItems().contains(external)) {
            comboBoxForInternalOrExternal.getItems().addAll(internal, external);
        }

        comboBoxForInternalOrExternal.setCursor(Cursor.HAND);


    }

    /**
     * Set a default value for comboBox.
     * */
    private void setComboBoxForInternalOrExternalSelectItem(){
        comboBoxForInternalOrExternal.setValue(comboBoxForInternalOrExternal.getItems().getFirst());
    }

    /**
     * Method used to fill vBox the root layout.
     * */
    private void fillVBox(){
        vBox.getChildren().addAll(
                hBoxTitle,
                hBoxTextField,
                hBoxChoiceBox,
                hBoxForInternalOrExternal,
                hBoxButton
        );
        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(vBoxSpacing);
        vBox.setStyle("-fx-background-color: #0CABB2 #A18A8A #ffa #403542 #582E35 #C7B480");
    }

    /**
     * Setter for exportController.
     * @param exportController : ExportController
     * */
    public void setExportController(ExportController exportController){
        this.exportController = exportController;
    }

    /**
     * Get value in name textField.
     * */
    public String getFileName(){
        return fileName.getText();
    }

    /**
     * Get value in choiceBox.
     * */
    public String getFileType(){
        return choiceBoxFileType.getSelectionModel().getSelectedItem();
    }

    /**
     * Method used to show ExportView.
     * */
    public void showExportView(){
        Scene scene = new Scene(vBox);
        stage.setScene(scene);
        stage.setTitle("Export");
        stage.setResizable(false);
        stage.setWidth(exportStageWidth);
        stage.setHeight(exportStageHeight);
        PrincipalViewUtil.addIcon(stage, PrincipalViewUtil.ICON_IMAGE_PATH);
        stage.show();
    }

    /**
     * Method used to clear name textField.
     * */
    public void clearTextField() {
        fileName.clear();
        choiceBoxFileType.setValue(choiceObservableList.getFirst());
    }

    /**
     * Get comboBox value.
     * */
    public String getComboBoxValue() {
        return comboBoxForInternalOrExternal.getSelectionModel().getSelectedItem();
    }

    /**
     * Method used to hide some items in <i>Export view</i> interface.(HBox for name textField and choiceBox).
     * */
    private void exportBinComboBoxWithTextFieldAndChoiceBox(){

        exportController.exportBindComboBoxWithTextFieldAndChoiceBox();

    }

    /**
     * Getter for comboBoxForInternalOrExternal.
     * @return {@code comboBoxForInternalOrExternal} : ComboBox
     * */
    public ComboBox<String> getComboBoxForInternalOrExternal(){
        return comboBoxForInternalOrExternal;
    }


    /*--------------------------------------------IMPORT_DATA_SECTION--------------------------------------------*/


    /**
     * Method used to initialize <i>Import view</i> interface.
     * */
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
        setDisableTextField(true);
        clearFirstComboBoxValue();

    }

    /**
     * Method used change <code>save</code> button into <code>Import</code> one.
     * */
    private void changeButtonToImportButton(){
        save = new Button("Import", PrincipalViewUtil.getImageView(PrincipalViewUtil.IMPORT_IMAGE_PATHS));
        save.setOnAction(e -> {
            exportController.takeExportRequest("Import");
        });
    }

    /**
     * Method used to close <i>Import view</i>.
     * */
    private void setImportCancelOnAction(){
        cancel.setOnAction(e -> {
            exportController.takeExportRequest("Cancel Import");
        });
    }

    /**
     * Method used to show <i>Import view</i>.
     * */
    public void showImportView() {
        Scene scene = new Scene(vBox);
        importStage.setScene(scene);
        importStage.setTitle("Import");
        importStage.setResizable(false);
        importStage.setWidth(importStageWidth);
        importStage.setHeight(importStageHeight);
        PrincipalViewUtil.addIcon(importStage, PrincipalViewUtil.ICON_IMAGE_PATH);
        importStage.show();
    }

    /**
     * Method used to hide some items in <i>Import view</i> interface.(HBox for name textField and choiceBox).
     * */
    public void bindComboBoxWithTextFieldAndChoiceBox(){

        exportController.importBindComboBoxWithTextFieldAndChoiceBox();

    }


    /**
     * Method used to clear <code>hBoxTextField</code> : HBox.
     * */
    public void clearHBoxFileName(){
        hBoxTextField.getChildren().clear();
    }

    /**
     * Method used to clear <code>hBoxChoiceBox</code> : HBox.
     * */
    public void clearHBoxChoiceBox(){
        hBoxChoiceBox.getChildren().clear();
    }

    /**
     * Delete the comboBox first item.
     * */
    private void clearFirstComboBoxValue(){
        comboBoxForInternalOrExternal.getItems().removeFirst();
    }

    /**
     * Set disable <code>fileName</code> : TextField and <code>choiceBoxFileType</code> : ChoiceBox.
     * */
    public void setDisableTextField(boolean boll){
        fileName.clear();
        fileName.setDisable(boll);
        choiceBoxFileType.setDisable(boll);
    }


    /*--------------------------------------------IMPORT_DATA_SECTION--------------------------------------------*/
}
