package fr.tours.univ.etu.principalapplication.View.HireInfoView;

import fr.tours.univ.etu.principalapplication.Controller.HireInfoController.ControllerHireInfo;
import fr.tours.univ.etu.principalapplication.Model.HireInfo.PaymentSlipModel;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.util.Callback;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.UUID;

/**
 * ViewPaymentSlip class representing a view for employee payment slip.<br>
 * This class implements the <code>Initializable</code> interface.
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
public class ViewPaymentSlip implements Initializable {


    /**
     * An instance of ControllerHireInfo.
     * */
    private ControllerHireInfo controllerHireInfo;

    /**
     * All components of <i>ViewPaymentSlip</i>.
     * */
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
    private TableView<PaymentSlipModel> tableView;

    @FXML
    private TableColumn<PaymentSlipModel, UUID> uuidColumn;
    @FXML
    private TableColumn<PaymentSlipModel, String> nameColumn;
    @FXML
    private TableColumn<PaymentSlipModel, String> surnameColumn;
    @FXML
    private TableColumn<PaymentSlipModel, LocalDate> hireDateColumn;
    @FXML
    private TableColumn<PaymentSlipModel, LocalDate> monthColumn;
    @FXML
    private TableColumn<PaymentSlipModel, Double> salaryColumn;
    @FXML
    private TableColumn<PaymentSlipModel, String> dateRangeColumn;
    @FXML
    private TableColumn<PaymentSlipModel, Double> primeColumn;

    /**
     * Method used to handle <i>Close</i> action when user click on <code>close</code> button.
     * */
    @FXML
    void handleClose() {
        controllerHireInfo.takePaymentSlipRequest("Close Payment Slip");
    }

    /**
     * Method used to handle <i>Export</i> action when user click on <code>export</code> button.
     * */
    @FXML
    void handleExport() {
        controllerHireInfo.takePaymentSlipRequest("Export Payment Slip");
    }

    /**
     * Method used to handle <i>Save</i> action when user click on <code>save</code> button.
     * */
    @FXML
    void handleSave() {
        controllerHireInfo.takePaymentSlipRequest("Save Payment Slip");
    }

    /**
     * Method called when <i>ViewPaymentSlip</i> start to initialize the view.
     * @param location : URL to find ViewPaymentSlip fxml file
     * @param resources : ResourceBundle
     * */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initTableViewAndColumns();
        setEditable(false);
        setCursor();
        System.out.println("Salary Slip View.");
    }

    /**
     * Method used to set some contents disable or able.
     * @param editable : boolean
     * */
    private void setEditable(boolean editable) {
        endMonth.setEditable(editable);
        monthToPay.setEditable(editable);
        salaryTextField.setEditable(editable);
        startMonth.setEditable(editable);
    }

    /**
     * Set hand cursor to some contents.
     * */
    private void setCursor(){
        endMonth.setCursor(Cursor.HAND);
        monthToPay.setCursor(Cursor.HAND);
        startMonth.setCursor(Cursor.HAND);
    }

    /**
     * Setter for controllerHireInfo.
     * @param controllerHireInfo : ControllerHireInfo
     * */
    public void setControllerHireInfo(ControllerHireInfo controllerHireInfo) {
        this.controllerHireInfo = controllerHireInfo;
    }

    /**
     * Method used to configure all tableView column.
     * */
    public void initTableViewAndColumns(){
        uuidColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PaymentSlipModel, UUID>, ObservableValue<UUID>>() {
            @Override
            public ObservableValue<UUID> call(TableColumn.CellDataFeatures<PaymentSlipModel, UUID> param) {
                return new ObservableValueBase<UUID>() {
                    @Override
                    public UUID getValue() {
                        return param.getValue().getUuid();
                    }
                };
            }
        });

        nameColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PaymentSlipModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<PaymentSlipModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getName();
                    }
                };
            }
        });

        surnameColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PaymentSlipModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<PaymentSlipModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getSurname();
                    }
                };
            }
        });

        hireDateColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PaymentSlipModel, LocalDate>, ObservableValue<LocalDate>>() {
            @Override
            public ObservableValue<LocalDate> call(TableColumn.CellDataFeatures<PaymentSlipModel, LocalDate> param) {
                return new ObservableValueBase<LocalDate>() {
                    @Override
                    public LocalDate getValue() {
                        return param.getValue().getHireDate();
                    }
                };
            }
        });

        dateRangeColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PaymentSlipModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<PaymentSlipModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getDateRange();
                    }
                };
            }
        });

        monthColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PaymentSlipModel, LocalDate>, ObservableValue<LocalDate>>() {
            @Override
            public ObservableValue<LocalDate> call(TableColumn.CellDataFeatures<PaymentSlipModel, LocalDate> param) {
                return new ObservableValueBase<LocalDate>() {
                    @Override
                    public LocalDate getValue() {
                        return param.getValue().getMonth();
                    }
                };
            }
        });

        primeColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PaymentSlipModel, Double>, ObservableValue<Double>>() {
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<PaymentSlipModel, Double> param) {
                return new ObservableValueBase<Double>() {
                    @Override
                    public Double getValue() {
                        return param.getValue().getPrime();
                    }
                };
            }
        });

        salaryColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<PaymentSlipModel, Double>, ObservableValue<Double>>() {
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<PaymentSlipModel, Double> param) {
                return new ObservableValueBase<Double>() {
                    @Override
                    public Double getValue() {
                        return param.getValue().getSalary();
                    }
                };
            }
        });
    }

    /**
     * Getters.
     * */
    public DatePicker getEndMonth() {
        return endMonth;
    }

    public DatePicker getMonthToPay() {
        return monthToPay;
    }

    public TextField getPrimeTextField() {
        return primeTextField;
    }

    public TextField getSalaryTextField() {
        return salaryTextField;
    }

    public DatePicker getStartMonth() {
        return startMonth;
    }

    public TableView<PaymentSlipModel> getTableView() {
        return tableView;
    }
}
