package fr.tours.univ.etu.principalapplication.View.HireInfoView;

import fr.tours.univ.etu.principalapplication.Controller.HireInfoController.ControllerHireInfo;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class ViewPaymentSlip implements Initializable {



    private ControllerHireInfo controllerHireInfo;

    @FXML
    private Button close;

    @FXML
    private DatePicker endMonth;

    @FXML
    private Button export;

    @FXML
    private DatePicker monthToPay;

    @FXML
    private TextField primeTextField;

    @FXML
    private TextField salaryTextField;

    @FXML
    private Button save;

    @FXML
    private DatePicker startMonth;

    @FXML
    private TableView<?> tableView;

    @FXML
    void handleClose() {
        controllerHireInfo.takePaymentSlipRequest("Close Payment Slip");
    }

    @FXML
    void handleExport() {
        controllerHireInfo.takePaymentSlipRequest("Export Payment Slip");
    }

    @FXML
    void handleSave() {
        controllerHireInfo.takePaymentSlipRequest("Save Payment Slip");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("Salary Slip View.");
    }

    public void setControllerHireInfo(ControllerHireInfo controllerHireInfo) {
        this.controllerHireInfo = controllerHireInfo;
    }
}
