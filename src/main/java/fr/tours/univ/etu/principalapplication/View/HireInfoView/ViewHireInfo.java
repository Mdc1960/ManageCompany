package fr.tours.univ.etu.principalapplication.View.HireInfoView;

import fr.tours.univ.etu.principalapplication.Controller.HireInfoController.ControllerHireInfo;
import fr.tours.univ.etu.principalapplication.Model.HireInfo.HireInfoModel;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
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

public class ViewHireInfo {

    ControllerHireInfo controllerHireInfo;


    private SplitPane splitPane;
    private VBox vBoxForInfo;
    private VBox vBoxForVisualInfo;
    private ListView<HireInfoModel> listViewForInfo;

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

    public void initialize() {
        initAllContents();
        fillHBoxTitle();
        fillHBoxPaymentSlip();
        fillVBoxForVisualInfo();
        fillGridPane();
        fillHBoxForButtons();
        fillVBoxForInfo();
        fillSplitPane();
        setButtonsOnActions();
        loadInitialValues();
        setCursorToButtons();
    }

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

        setPromptTextToTextFields();
        hireDatePicker.setEditable(false);

        save = new Button("Save", PrincipalViewUtil.getImageView(PrincipalViewUtil.SAVE_IMAGE_PATHS));
        close = new Button("Close", PrincipalViewUtil.getImageView(PrincipalViewUtil.LOCK_IMAGE_PATHS));
    }

    private void setPromptTextToTextFields(){

        salaryTextField.setPromptText("Salary");
        emailTextField.setPromptText("Email");
        phoneTextField.setPromptText("Phone");
        addressTextField.setPromptText("Address");
        cityTextField.setPromptText("City");
        stateTextField.setPromptText("State");
    }

    private void fillHBoxTitle() {
        titleLabel.setAlignment(Pos.CENTER);

        titleLabel.setStyle("-fx-text-fill: blue;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 20px");

        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);

    }

    private void fillHBoxPaymentSlip(){

        paymentSlipButton.setContentDisplay(ContentDisplay.TOP);

        hBoxPaymentSlip.setAlignment(Pos.CENTER);

        hBoxPaymentSlip.getChildren().add(paymentSlipButton);
    }

    private void fillVBoxForVisualInfo() {
        vBoxForVisualInfo.setAlignment(Pos.CENTER);
        vBoxForVisualInfo.setSpacing(10);

        vBoxForVisualInfo.getChildren().addAll(hBoxTitle,listViewForInfo,hBoxPaymentSlip);

    }

    private void fillGridPane(){

        gridPaneForInfo.setHgap(10);
        gridPaneForInfo.setVgap(10);
        gridPaneForInfo.setAlignment(Pos.CENTER);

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

    private void fillHBoxForButtons() {
        hBoxForButtons.setAlignment(Pos.CENTER);
        hBoxForButtons.setSpacing(50);
        hBoxForButtons.getChildren().addAll(close,save);
    }

    private void fillVBoxForInfo(){
        vBoxForInfo.setAlignment(Pos.CENTER);
        vBoxForInfo.setSpacing(30);

        VBox.setMargin(gridPaneForInfo,new Insets(25,0,0,0));

        vBoxForInfo.getChildren().addAll(gridPaneForInfo,hBoxForButtons);

    }

    private void fillSplitPane(){
        splitPane.setStyle("-fx-background-color: #BDF #E39495 #4D3D10 #582E35 #C7B480 #ffa");
        splitPane.getItems().addAll(vBoxForInfo,vBoxForVisualInfo);
    }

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
    }

    private void setCursorToButtons(){
        save.setCursor(Cursor.HAND);
        close.setCursor(Cursor.HAND);
        paymentSlipButton.setCursor(Cursor.HAND);
    }

    public void setControllerHireInfo(ControllerHireInfo controllerHireInfo) {
        this.controllerHireInfo = controllerHireInfo;
    }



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

    private void loadInitialValues(){
        listViewForInfo.setItems(ControllerHireInfo.hireInfoModelObservableList);
    }


    public void closeStage() {
        stage.close();
    }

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
}
