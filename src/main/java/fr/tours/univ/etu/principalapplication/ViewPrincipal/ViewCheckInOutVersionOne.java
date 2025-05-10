package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut.CheckInOutFirstModel;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;


import java.util.ArrayList;
import java.util.UUID;

public class ViewCheckInOutVersionOne {

    private ControllerPrincipal controllerPrincipal;

    private VBox vbox;
    private HBox hBoxTitle;
    private HBox hBoxTableView;
    private HBox hBoxButtons;

    private Label titleLabel;
    private TableView<CheckInOutFirstModel> tableView;

    private TableColumn<CheckInOutFirstModel, UUID> employeeId;
    private TableColumn<CheckInOutFirstModel, String> employeeFullName;
    private TableColumn<CheckInOutFirstModel, String> checkInOutDay;
    private TableColumn<CheckInOutFirstModel, String> checkIn;
    private TableColumn<CheckInOutFirstModel, String> checkOut;

    private Button exportButton;
    private Button resetButton;
    private Button importButton;

    private static final Stage stage = new Stage();


    public void initialize(){
        initContents();
        fillHBoxTitle();
        fillHBoxButtons();
        fillHBoxTableView();
        initTableViewAndTableColumns();
        fillVBox();
        initialValueInTableView();
        loadCheckInOut();
    }

    private void initContents(){
        vbox = new VBox();
        hBoxTitle = new HBox();
        hBoxTableView = new HBox();
        hBoxButtons = new HBox();
        titleLabel = new Label("MANAGE CHECK IN OUT");
        tableView = new TableView<>();
        employeeId = new TableColumn<>("EMPLOYEE UUID");
        employeeFullName = new TableColumn<>("FULL NAME");
        checkInOutDay = new TableColumn<>("DAY");
        checkIn = new TableColumn<>("CHECK IN");
        checkOut = new TableColumn<>("CHECK OUT");
        initButtons();
        setOnActionButtons();
    }

    private void initialValueInTableView(){
        tableView.setItems(ControllerPrincipal.checkInOutObservableList);
    }



    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal){
        this.controllerPrincipal = controllerPrincipal;
    }

    private void fillHBoxTitle(){
        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);
    }

    private void fillHBoxTableView(){
        hBoxTableView.getChildren().add(tableView);
        hBoxTableView.setAlignment(Pos.CENTER);
        hBoxTableView.setSpacing(10);
    }

    private void fillHBoxButtons(){
        hBoxButtons.getChildren().addAll(
                exportButton,
                resetButton,
                importButton
        );
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.setSpacing(200);
    }

    private void initButtons(){
        exportButton = new Button("Export");
        resetButton = new Button("Reset");
        importButton = new Button("Import");
    }

    private void setOnActionButtons(){
        exportButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Export");
        });
        resetButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Reset");
        });
        importButton.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Import");
        });
    }

    private void initTableViewAndTableColumns(){
        tableView.getColumns().addAll(
                employeeId,
                employeeFullName,
                checkInOutDay,
                checkIn,
                checkOut
        );
        tableView.setPrefWidth(900);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        employeeId.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, UUID>, ObservableValue<UUID>>() {
            @Override
            public ObservableValue<UUID> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, UUID> param) {
                return new ObservableValueBase<UUID>() {
                    @Override
                    public UUID getValue() {
                        return param.getValue().getEmployeeId();
                    }
                };
            }
        });

        employeeFullName.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getEmployeeFullName();
                    }
                };
            }
        });

        checkInOutDay.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getDayPointing();
                    }
                };
            }
        });

        checkIn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getCheckIn();
                    }
                };
            }
        });

        checkOut.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutFirstModel, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutFirstModel, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getCheckOut();
                    }
                };
            }
        });

    }

    private void fillVBox(){
        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxTableView,
                hBoxButtons
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(10);
    }

    public void showCheckInOut(){
        PrincipalUtil.setCenterVBox(vbox);
    }

    private void loadCheckInOut(){
        ArrayList<CheckInOutFirstModel> list = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);

        if (list != null && !list.isEmpty()) {
            ControllerPrincipal.checkInOutObservableList.clear();
            for (CheckInOutFirstModel checkInOutFirstModel : list) {
                System.out.println("CHECK !=! " + checkInOutFirstModel);
                ControllerPrincipal.checkInOutObservableList.add(checkInOutFirstModel);
            }
        }
        tableView.setItems(ControllerPrincipal.checkInOutObservableList);

    }

    public void filteredByEmployeeUUID(UUID uuid){
        ObservableList<CheckInOutFirstModel> observableList = FXCollections.observableArrayList();
        ArrayList<CheckInOutFirstModel> listEmployee = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);

        if (listEmployee != null && !listEmployee.isEmpty()) {
            for (CheckInOutFirstModel checkInOutFirstModel : listEmployee) {
                //System.out.println(uuid + "?=? " + checkInOutFirstModel.getEmployeeId());
                if (uuid.equals(checkInOutFirstModel.getEmployeeId())){
                    System.out.println("OK !");
                    observableList.add(checkInOutFirstModel);
                }
            }
        }

        if (!ControllerPrincipal.filterCheckInOutObservableList.isEmpty()){
            for (CheckInOutFirstModel checkInOutFirstModel : ControllerPrincipal.filterCheckInOutObservableList) {
                if (uuid.equals(checkInOutFirstModel.getEmployeeId())){
                    System.out.println("OK !");
                    observableList.add(checkInOutFirstModel);
                }
            }
        }

        tableView.setItems(observableList);

        showFilterByEmployeeUUIDView();
    }

    public void initializeFilterByEmployeeUUID(){
        initContents();
        fillHBoxTitle();
        fillHBoxButtons();
        fillHBoxTableView();
        initTableViewAndTableColumns();
        fillVBox();
        initialValueInTableView();
        setVisibleAllContentExceptTableView(false);
    }

    private void showFilterByEmployeeUUIDView() {
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Filter Check In Out By Employee UUID");
        stage.show();
    }

    private void setVisibleAllContentExceptTableView(boolean boll) {
        titleLabel.setVisible(boll);
        exportButton.setVisible(boll);
        resetButton.setVisible(boll);
        importButton.setVisible(boll);
    }


}
