package fr.tours.univ.etu.principalapplication.Export;

import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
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

    private static final ObservableList<String> choiceObservableList = FXCollections.observableArrayList();


    public void initialize() {
        initContents();
        fillHBoxButton();
        fillChoiceBox();
        fillHBoxForInternalOrExternal();
        fillHBoxTitle();
        fillHBoxChoiceBox();
        fillHBoxTextField();
        setButtonsOnAction();
        fillVBox();
        fillComboBox();
    }

    private void initContents(){
        vBox = new VBox();
        hBoxButton = new HBox();
        hBoxTitle = new HBox();
        hBoxTextField = new HBox();
        hBoxChoiceBox = new HBox();
        hBoxForInternalOrExternal = new HBox();
        labelTitle = new Label("Export Data");
        fileName = new TextField();
        fileName.setPromptText("i.e : FileName ; name");
        choiceBoxFileType = new ChoiceBox<>();
        comboBoxForInternalOrExternal = new ComboBox<>();
        cancel = new Button("Cancel", PrincipalUtil.getImageView(PrincipalUtil.LOCK_IMAGE_PATHS));
        save = new Button("Save",PrincipalUtil.getImageView(PrincipalUtil.SAVE_IMAGE_PATHS));

        save.setFocusTraversable(false);
        cancel.setFocusTraversable(false);
        fileName.setFocusTraversable(false);
        choiceBoxFileType.setFocusTraversable(false);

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

    private void fillComboBox(){
        String internal = "Internal Export";
        String external = "External Export";

        if (!comboBoxForInternalOrExternal.getItems().contains(internal) && !comboBoxForInternalOrExternal.getItems().contains(external)) {
            comboBoxForInternalOrExternal.getItems().addAll(internal, external);
        }

        comboBoxForInternalOrExternal.setCursor(Cursor.HAND);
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

    private void setButtonsOnAction(){
        cancel.setOnAction(e -> {
            exportController.takeExportRequest("Cancel");
        });
        save.setOnAction(e -> {
            exportController.takeExportRequest("Save");
        });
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
}
