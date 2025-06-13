package fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView;

import fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController.ControllerCheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.application.Platform;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;

/**
 * ViewCheckInOutIssue class representing a view for employee check in/out issue.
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
public class ViewCheckInOutIssue {

    /**
     * An instance of ControllerCheckInOutIssue.
     * */
    private ControllerCheckInOutIssue controllerCheckInOutIssue;

    /**
     * All contents of ViewCheckInOutIssue.
     * */
    private Label titleLabel ;
    private TableView<CheckInOutIssue> tableViewPointingIssue;
    private TableColumn<CheckInOutIssue,String> columnUUIDFullName;
    private TableColumn<CheckInOutIssue, String> columnDate;
    private TableColumn<CheckInOutIssue, String> columnDescription;
    private Button resetButton;
    private Button deleteButton;
    private Button closeButton;
    private VBox vbox;
    private HBox hBoxTitle;
    private HBox hBoxTableView;
    private HBox hBoxButtons;

    private static final Stage stage = new Stage();

    private static final int tableViewWidth = 800;

    private static final int stageWidth = 900;
    private static final int stageHeight = 500;

    private static final int vBoxSpacing = 10;
    private static final int hBoxButtonsSpacing = 50;
    private static final int hBoxTableViewSpacing = 10;

    /**
     * Setter for controllerCheckInOutIssue.
     * @param controllerCheckInOutIssue : ControllerCheckInOutIssue
     * */
    public void setControllerCheckInOutIssue(ControllerCheckInOutIssue controllerCheckInOutIssue){
        this.controllerCheckInOutIssue = controllerCheckInOutIssue;
    }

    /**
     * Method used to initialize ViewCheckInOutIssue.
     * */
    public void initialize(){
        initContent();
        fillHBoxTitle();
        fillHBoxButtons();

        fillHBoxTableView();
        initTableViewAndTableColumns();
        fillVBox();
        setOnActionButtons();
        setHandCursorToButtons();

        Platform.runLater(this::loadData);

    }

    private void loadData(){
        controllerCheckInOutIssue.loadCheckInOutIssue();
    }

    /**
     * Initialize all contents of ViewCheckInOutIssue.
     * */
    private void initContent(){
        vbox = new VBox();
        hBoxTitle = new HBox();
        hBoxTableView = new HBox();
        hBoxButtons = new HBox();
        titleLabel = new Label("Manage Check In Out Issues");
        tableViewPointingIssue = new TableView<>();
        columnUUIDFullName = new TableColumn<>("UUID & Full Name");
        columnDate = new TableColumn<>("Date & Time");
        columnDescription = new TableColumn<>("Description");
        resetButton = new Button("Reset", PrincipalViewUtil.getImageView(PrincipalViewUtil.RESET_IMAGE_PATHS));
        deleteButton = new Button("Delete",PrincipalViewUtil.getImageView(PrincipalViewUtil.DELETE_IMAGE_PATHS));
        closeButton = new Button("Close",PrincipalViewUtil.getImageView(PrincipalViewUtil.LOCK_IMAGE_PATHS));

    }

    /**
     * Fill hBox for titleLabel.
     * */
    private void fillHBoxTitle(){
        titleLabel.setStyle("-fx-text-fill: white;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");
        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);
    }

    /**
     * Fill hBox for tableView.
     * */
    private void fillHBoxTableView(){

        hBoxTableView.getChildren().add(tableViewPointingIssue);
        hBoxTableView.setAlignment(Pos.CENTER);
        hBoxTableView.setSpacing(hBoxTableViewSpacing);
    }

    /**
     * Fill hBox for buttons.
     * */
    private void fillHBoxButtons(){
        hBoxButtons.getChildren().addAll(
                deleteButton,
                resetButton,
                closeButton
        );
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.setSpacing(hBoxButtonsSpacing);
    }

    /**
     * Set hand cursor to buttons.
     * */
    private void setHandCursorToButtons(){

        resetButton.setCursor(Cursor.HAND);
        deleteButton.setCursor(Cursor.HAND);
        closeButton.setCursor(Cursor.HAND);
    }

    /**
     * Fill vBox representing the root layout.
     * */
    private void fillVBox(){

        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxTableView,
                hBoxButtons
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(vBoxSpacing);
        vbox.setStyle("-fx-background-color: #530808 #E39495 #4D3D10 #582E35 #C7B480 #ffa");
    }

    /**
     * Set on action all buttons. This method delegates tasks to <code>controllerCheckInOutIssue</code>.
     * */
    private void setOnActionButtons(){
        deleteButton.setOnAction(e -> {
            controllerCheckInOutIssue.takeCheckInOutIssuesManageRequest("Delete");
        });
        resetButton.setOnAction(e -> {
            controllerCheckInOutIssue.takeCheckInOutIssuesManageRequest("Reset");
        });
        closeButton.setOnAction(e -> {
            controllerCheckInOutIssue.takeCheckInOutIssuesManageRequest("Close");
        });

    }

    /**
     * Configure all tableView columns.
     * */
    @SuppressWarnings("unchecked")
    private void initTableViewAndTableColumns(){

        tableViewPointingIssue.getColumns().addAll(
                columnUUIDFullName,
                columnDate,
                columnDescription
        );
        tableViewPointingIssue.setPrefWidth(tableViewWidth);
        tableViewPointingIssue.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        columnUUIDFullName.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutIssue, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutIssue, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().toString();
                    }
                };
            }
        });

        columnDate.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutIssue, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutIssue, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getDate();
                    }
                };
            }
        });

        columnDescription.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<CheckInOutIssue, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<CheckInOutIssue, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getDescription();
                    }
                };
            }
        });

        PrincipalViewUtil.wrappingCheckInOutTableViewColumn(columnUUIDFullName);
        PrincipalViewUtil.wrappingCheckInOutTableViewColumn(columnDate);
        PrincipalViewUtil.wrappingCheckInOutTableViewColumn(columnDescription);

    }

    /**
     * Method used to display ViewCheckInOutIssue.
     * */
    public void showViewCheckInOutIssue(){
        stage.close();
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Check In Out Issues");
        stage.setWidth(stageWidth);
        stage.setHeight(stageHeight);
        PrincipalViewUtil.addIcon(stage, PrincipalViewUtil.ICON_IMAGE_PATH_FOR_ISSUES);
        stage.show();
    }

    /**
     * Getter for tableView.
     * @return <code>tableViewPointingIssue</code> : TableView
     * */
    public TableView<CheckInOutIssue> getTableViewPointingIssue(){
        return tableViewPointingIssue;
    }

    /**
     * Close stage on which ViewCheckInOutIssue is shown.
     * */
    public void closeStage(){
        stage.close();
    }


}
