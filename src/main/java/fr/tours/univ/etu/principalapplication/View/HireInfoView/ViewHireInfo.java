package fr.tours.univ.etu.principalapplication.View.HireInfoView;

import fr.tours.univ.etu.principalapplication.Controller.HireInfoController.ControllerHireInfo;
import fr.tours.univ.etu.principalapplication.Model.HireInfo.HireInfoModel;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * ViewHireInfo class representing a view for employee hire information.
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
public class ViewHireInfo {

    /**
     * An instance of ControllerHireInfo.
     * */
    ControllerHireInfo controllerHireInfo;


    /**
     * All contents of ViewHireInfo
     * */
    private SplitPane splitPane;
    private VBox vBoxForInfo;
    private VBox vBoxForVisualInfo;
    private ListView<HireInfoModel> listViewForInfo;

    private TextArea textAreaForInfo;
    private DatePicker birthDatePicker;

    private RadioButton maleRadioButton;
    private RadioButton femaleRadioButton;
    private ChoiceBox<String> weddingStatusChoiceBox;
    private TextField nbChildrenTextField;

    private HBox hBoxForMale;
    private HBox hBoxForFemale;

    private Label nbChildrenLabel;
    private Label weddingStatusLabel;
    private Label femaleRadioButtonLabel;
    private Label maleRadioButtonLabel;
    private Label birthDateLabel;
    private Label checkLabel;
    private CheckBox checkBox;

    private GridPane grid;

    private DatePicker hireDatePicker;
    private TextField salaryTextField;
    private TextField emailTextField;
    private TextField phoneTextField;
    private TextField addressTextField;
    private TextField cityTextField;
    private TextField stateTextField;



    private Label hireDateLabel;
    private Label salaryLabel;
    private Label emailLabel;
    private Label phoneLabel;
    private Label addressLabel;
    private Label cityLabel;
    private Label stateLabel;

    private GridPane gridPaneForInfo;

    private HBox hBoxTitle;
    private Label titleLabel;

    private HBox hBoxPaymentSlip;
    private Button paymentSlipButton;

    private HBox hBoxForButtons;

    private Button save;
    private Button close;

    private static final Stage stage = new Stage();;

    /**
     * Method used to initialize ViewHireInfo interface.
     * */
    public void initialize() {
        initAllContents();
        fillHBoxTitle();
        fillHBoxPaymentSlip();
        fillVBoxForVisualInfo();
        fillGridPane();
        fillHBoxForButtons();
        fillVBoxForInfo();
        fillHBoxMF();
        fillWeddingStatusChoiceBox();
        fillSplitPane();
        setButtonsOnActions();
        loadInitialValues();
        setCursorToButtons();
    }

    /**
     * Method used to initialize all contents of ViewHireInfo.
     * */
    private void initAllContents(){
        splitPane = new SplitPane();
        splitPane.setDividerPositions(0.5);
        splitPane.setOrientation(Orientation.HORIZONTAL);
        vBoxForInfo = new VBox();
        vBoxForVisualInfo = new VBox();
        listViewForInfo = new ListView<>();
        hireDatePicker = new DatePicker();
        salaryTextField = new TextField();
        hBoxTitle = new HBox();
        hBoxForButtons = new HBox();
        titleLabel = new Label("Employee Hire & Salary Information");
        grid = new GridPane();

        hBoxPaymentSlip = new HBox();
        paymentSlipButton = new Button("Payment Slip",PrincipalViewUtil.getImageView(PrincipalViewUtil.PAYMENT_SLIP_ICON_IMAGE_PATH));

        gridPaneForInfo = new GridPane();
        hireDateLabel = new Label("Hire Date : ");
        salaryLabel = new Label("Salary : ");

        emailLabel = new Label("Email : ");
        phoneLabel = new Label("Phone : ");
        addressLabel = new Label("Address : ");
        cityLabel = new Label("City : ");
        stateLabel = new Label("State : ");

        emailTextField = new TextField();
        phoneTextField = new TextField();
        addressTextField = new TextField();
        cityTextField = new TextField();
        stateTextField = new TextField();


        textAreaForInfo = new TextArea();
        birthDatePicker = new DatePicker();
        maleRadioButton = new RadioButton();
        femaleRadioButton = new RadioButton();
        weddingStatusChoiceBox = new ChoiceBox<>();
        nbChildrenTextField = new TextField();
        checkLabel = new Label("Update : ");
        checkBox = new CheckBox();

        hBoxForMale = new HBox();
        hBoxForFemale = new HBox();

        nbChildrenLabel = new Label("Number Of Children : ");
        weddingStatusLabel = new Label("Wedding Status : ");
        femaleRadioButtonLabel = new Label("Female");
        maleRadioButtonLabel = new Label("Male");
        birthDateLabel = new Label("Birth Date : ");


        setPromptTextToTextFields();
        hireDatePicker.setEditable(false);
        birthDatePicker.setEditable(false);
        textAreaForInfo.setEditable(false);


        save = new Button("Save", PrincipalViewUtil.getImageView(PrincipalViewUtil.SAVE_IMAGE_PATHS));
        close = new Button("Close", PrincipalViewUtil.getImageView(PrincipalViewUtil.LOCK_IMAGE_PATHS));
    }

    /**
     * Set promptText to some contents.
     * */
    private void setPromptTextToTextFields(){

        salaryTextField.setPromptText("Salary");
        emailTextField.setPromptText("Email");
        phoneTextField.setPromptText("Phone");
        addressTextField.setPromptText("Address");
        cityTextField.setPromptText("City");
        stateTextField.setPromptText("State");
        nbChildrenTextField.setPromptText("Number Of Children");
    }

    /**
     * Fill hBoxTile.
     * */
    private void fillHBoxTitle() {
        titleLabel.setAlignment(Pos.CENTER);

        titleLabel.setStyle("-fx-text-fill: blue;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 20px");

        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);

    }

    /**
     * Fill hBoxGender.
     * */
    private void fillHBoxMF(){
        hBoxForMale.setAlignment(Pos.CENTER);
        hBoxForFemale.setAlignment(Pos.CENTER);

        hBoxForFemale.getChildren().addAll(femaleRadioButtonLabel,femaleRadioButton);
        hBoxForMale.getChildren().addAll(maleRadioButtonLabel,maleRadioButton);

        hBoxForMale.setSpacing(10);
        hBoxForFemale.setSpacing(10);
    }

    /**
     * Fill hBox for payment slip button.
     * */
    private void fillHBoxPaymentSlip(){

        paymentSlipButton.setContentDisplay(ContentDisplay.TOP);

        hBoxPaymentSlip.setAlignment(Pos.CENTER);

        hBoxPaymentSlip.getChildren().add(paymentSlipButton);
    }

    /**
     * Fill vBox for visualize Hire information.
     * */
    private void fillVBoxForVisualInfo() {
        vBoxForVisualInfo.setAlignment(Pos.CENTER);
        vBoxForVisualInfo.setSpacing(10);

        vBoxForVisualInfo.getChildren().addAll(hBoxTitle,listViewForInfo,hBoxPaymentSlip);

    }

    /**
     * Fill choiceBox for wedding status.
     * */
    private void fillWeddingStatusChoiceBox(){
        ObservableList<String> observableList = FXCollections.observableArrayList();
        observableList.addAll(
                "Single",
                "Married",
                "Divorced");
        weddingStatusChoiceBox.setItems(observableList);
    }

    /**
     * Add some contents to gridPane.
     * */
    private void fillGridPane(){

        gridPaneForInfo.setHgap(10);
        gridPaneForInfo.setVgap(10);
        gridPaneForInfo.setAlignment(Pos.CENTER);

        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(checkLabel,0,0);
        grid.add(checkBox,1,0);

        grid.add(birthDateLabel,0,1);
        grid.add(birthDatePicker,1,1);
        grid.add(hBoxForMale,0,2);
        grid.add(hBoxForFemale,1,2);
        grid.add(weddingStatusLabel,0,3);
        grid.add(weddingStatusChoiceBox,1,3);
        grid.add(nbChildrenLabel,0,4);
        grid.add(nbChildrenTextField,1,4);

        gridPaneForInfo.add(hireDateLabel,0,0);
        gridPaneForInfo.add(hireDatePicker,1,0);
        gridPaneForInfo.add(salaryLabel,0,1);
        gridPaneForInfo.add(salaryTextField,1,1);
        gridPaneForInfo.add(emailLabel,0,2);
        gridPaneForInfo.add(emailTextField,1,2);
        gridPaneForInfo.add(phoneLabel,0,3);
        gridPaneForInfo.add(phoneTextField,1,3);
        gridPaneForInfo.add(addressLabel,0,4);
        gridPaneForInfo.add(addressTextField,1,4);
        gridPaneForInfo.add(cityLabel,0,5);
        gridPaneForInfo.add(cityTextField,1,5);
        gridPaneForInfo.add(stateLabel,0,6);
        gridPaneForInfo.add(stateTextField,1,6);

    }

    /**
     * Add buttons to hBoxForButtons.
     * */
    private void fillHBoxForButtons() {
        hBoxForButtons.setAlignment(Pos.CENTER);
        hBoxForButtons.setSpacing(50);
        hBoxForButtons.getChildren().addAll(close,save);
    }

    /**
     * Fill vBox for an employee hire information.
     * */
    private void fillVBoxForInfo(){
        vBoxForInfo.setAlignment(Pos.CENTER);
        vBoxForInfo.setSpacing(30);

        VBox.setMargin(gridPaneForInfo,new Insets(0,0,0,0));

        vBoxForInfo.getChildren().addAll(textAreaForInfo,grid,gridPaneForInfo,hBoxForButtons);

    }

    /**
     * Fill splitPane with content.
     * */
    private void fillSplitPane(){
        splitPane.setStyle("-fx-background-color: #BDF #E39495 #4D3D10 #582E35 #C7B480 #ffa");
        splitPane.getItems().addAll(vBoxForInfo,vBoxForVisualInfo);
    }

    /**
     * Set on action all buttons. This method delegates tasks to <code>controllerHireInfo</code>.
     * */
    private void setButtonsOnActions() {
        save.setOnAction(e -> {
            controllerHireInfo.takeHireRequest("Save");
        });
        close.setOnAction(e -> {
            controllerHireInfo.takeHireRequest("Close");
        });
        paymentSlipButton.setOnAction(e->{
            controllerHireInfo.takeHireRequest("Payment Slip");
        });

        maleRadioButton.setOnAction(e->{
            controllerHireInfo.takeHireRequest("Male");
        });
        femaleRadioButton.setOnAction(e->{
            controllerHireInfo.takeHireRequest("Female");
        });
    }

    /**
     * Set hand cursor to some contents.
     * */
    private void setCursorToButtons(){
        save.setCursor(Cursor.HAND);
        close.setCursor(Cursor.HAND);
        paymentSlipButton.setCursor(Cursor.HAND);
        maleRadioButton.setCursor(Cursor.HAND);
        femaleRadioButton.setCursor(Cursor.HAND);
        hireDatePicker.setCursor(Cursor.HAND);
        birthDatePicker.setCursor(Cursor.HAND);
        weddingStatusChoiceBox.setCursor(Cursor.HAND);
        checkBox.setCursor(Cursor.HAND);
    }

    /**
     * Setter for controllerHireInfo.
     * @param controllerHireInfo : ControllerHireInfo
     * */
    public void setControllerHireInfo(ControllerHireInfo controllerHireInfo) {
        this.controllerHireInfo = controllerHireInfo;
    }


    /**
     * Method used to show employee hire information view interface.
     * */
    public void showHireInfo(){
        stage.close();
        Scene scene = new Scene(splitPane);
        stage.setScene(scene);
        stage.setTitle("Hire Information");
        stage.setWidth(900);
        stage.setHeight(600);
        PrincipalViewUtil.addIcon(stage, PrincipalViewUtil.ICON_IMAGE_PATH);
        stage.show();
    }

    /**
     * Load an existent hire information about an employee.
     * */
    private void loadInitialValues(){
        listViewForInfo.setItems(ControllerHireInfo.hireInfoModelObservableList);
    }

    /**
     * Close the stage on which ViewHireInfo is shown.
     * */
    public void closeStage() {
        stage.close();
    }

    /**
     * Getters.
     * */
    public ListView<HireInfoModel> getListViewForInfo() {
        return listViewForInfo;
    }

    public DatePicker getHireDatePicker() {
        return hireDatePicker;
    }

    public TextField getSalaryTextField() {
        return salaryTextField;
    }

    public TextField getEmailTextField() {
        return emailTextField;
    }

    public TextField getPhoneTextField() {
        return phoneTextField;
    }

    public TextField getAddressTextField() {
        return addressTextField;
    }

    public TextField getCityTextField() {
        return cityTextField;
    }

    public TextField getStateTextField() {
        return stateTextField;
    }
    public RadioButton getMaleRadioButton() {
        return maleRadioButton;
    }

    public RadioButton getFemaleRadioButton() {
        return femaleRadioButton;
    }

    public TextArea getTextAreaForInfo() {
        return textAreaForInfo;
    }

    public DatePicker getBirthDatePicker() {
        return birthDatePicker;
    }

    public ChoiceBox<String> getWeddingStatusChoiceBox() {
        return weddingStatusChoiceBox;
    }

    public TextField getNbChildrenTextField() {
        return nbChildrenTextField;
    }

    public Label getCheckLabel() {
        return checkLabel;
    }

    public CheckBox getCheckBox() {
        return checkBox;
    }
}
