package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut.CheckInOutFirstModel;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Callback;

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

    private Button export;
    private Button reset;
    private Button cancel;

    private static final ObservableList<CheckInOutFirstModel> checkInOutObservableList = FXCollections.observableArrayList();

    private static final CheckInOutFirstModel checkInOutFirstModel = new CheckInOutFirstModel();

    public void initialize(){
        initContents();
        fillHBoxTitle();
        fillHBoxButtons();
        fillHBoxTableView();
        initTableViewAndTableColumns();
        fillVBox();
        initialValueInTableView();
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
        checkInOutFirstModel.setEmployeeId(UUID.randomUUID());
        checkInOutFirstModel.setEmployeeFullName("A B");
        checkInOutFirstModel.setDayPointing("10-05-2025");
        checkInOutFirstModel.setCheckIn("03:15");
        checkInOutFirstModel.setCheckOut("-");

        if (!checkInOutObservableList.contains(checkInOutFirstModel)){
            checkInOutObservableList.add(checkInOutFirstModel);
        }
        tableView.setItems(checkInOutObservableList);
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
                export,
                reset,
                cancel
        );
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.setSpacing(200);
    }

    private void initButtons(){
        export = new Button("Export");
        reset = new Button("Reset");
        cancel = new Button("Cancel");
    }

    private void setOnActionButtons(){
        export.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Export");
        });
        reset.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Reset");
        });
        cancel.setOnAction(e -> {
            controllerPrincipal.takeCheckInOutRequest("Cancel");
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


}
