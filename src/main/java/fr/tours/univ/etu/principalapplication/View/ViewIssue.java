package fr.tours.univ.etu.principalapplication.View;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Model.Issues.ModelIssue;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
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
 * ViewIssue class used to show <i>Error</i> about <i>Employee</i> and <i>Department</i>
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
public class ViewIssue {

    /**
     * Attribute representing an instance of <i>ControllerPrincipal</i>.
     * */
    ControllerPrincipal controllerPrincipal;

    /**
     * Stage to show <i>ViewIssue</i> interface.
     * */
    private static final Stage stage = new Stage();

    /**
     * <i>VBox</i> element for the root layout.
     * */
    private VBox vbox;

    /**
     * <i>HBox</i> for title label.
     * */
    private HBox hBoxTitle;

    /**
     * <i>HBox</i> for tableView.
     * */
    private HBox hBoxTableView;

    /**
     * <i>HBox</i> for buttons.
     * */
    private HBox hBoxButtons;

    /**
     * <i>Label</i> for title.
     * */
    private Label titleLabel;

    /**
     * Attribute for tableView : <i>TableView</i>
     * */
    private TableView<ModelIssue> tableView;

    /**
     * Attribute for titleColumn : <i>TableColumn</i>
     * */
    private TableColumn<ModelIssue, String> titleColumn;

    /**
     * Attribute for descriptionColumn : <i>TableColumn</i>
     * */
    private TableColumn<ModelIssue, String> descriptionColumn;

    /**
     * <i>Button</i> to settle the issue.
     * */
    private Button settleIssueButton;

    /**
     * <i>Button</i> to reset all issue.
     * */
    private Button resetIssueButton;

    /**
     * <i>Button</i> to delete issue.
     * */
    private Button deleteIssueButton;

    /**
     * <i>Button</i> to close <i>ViewIssue</i> interface.
     * */
    private Button cancelIssueButton;


    private static final int buttonsWidth = 85;
    private static final int buttonsHeight = 25;

    private static final int tableViewWidth = 500;
    private static final int tableViewHeight = 300;

    private static final int stageWidth = 600;
    private static final int stageHeight = 450;

    private static final int vBoxSpacing = 10;
    private static final int hBoxButtonsSpacing = 50;



    /**
     * Entry point of <i>ViewIssue</i>.
     * */
    public void initialize() {
        initContent();
        fillHBoxTitle();
        fillHBoxTableView();
        fillHBoxButtons();
        setButtonsOnAction();
        fillVBox();
    }

    /**
     * Setter for controllerPrincipal : <i>ControllerPrincipal</i>.
     * @param controllerPrincipal : ControllerPrincipal
     * */
    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }

    /**
     * Initialize all contents of <i>ViewIssue</i>.
     * */
    private void initContent(){
        vbox = new VBox();
        hBoxTitle = new HBox();
        hBoxTableView = new HBox();
        hBoxButtons = new HBox();
        titleLabel = new Label("ISSUES MANAGEMENTS");
        tableView = new TableView<>();
        titleColumn = new TableColumn<>("ISSUE TITLE");
        descriptionColumn = new TableColumn<>("DESCRIPTION");
        settleIssueButton = new Button("Settle", PrincipalViewUtil.getImageView(PrincipalViewUtil.SETTLE_IMAGE_PATHS));
        resetIssueButton = new Button("Reset", PrincipalViewUtil.getImageView(PrincipalViewUtil.RESET_IMAGE_PATHS));
        deleteIssueButton = new Button("Delete", PrincipalViewUtil.getImageView(PrincipalViewUtil.DELETE_IMAGE_PATHS));
        cancelIssueButton = new Button("Cancel", PrincipalViewUtil.getImageView(PrincipalViewUtil.LOCK_IMAGE_PATHS));
    }

    /**
     * Method used to setOnAction all button.
     * */
    private void setButtonsOnAction(){
        settleIssueButton.setOnAction(e -> {
            controllerPrincipal.takeActionIssuesRequest("Settle");
        });
        resetIssueButton.setOnAction(e -> {
            controllerPrincipal.takeActionIssuesRequest("Reset");
        });
        deleteIssueButton.setOnAction(e -> {
            controllerPrincipal.takeActionIssuesRequest("Delete");
        });
        cancelIssueButton.setOnAction(e -> {
            controllerPrincipal.takeActionIssuesRequest("Cancel");
        });
    }

    /**
     * Method used to fill the title HBox.
     * */
    private void fillHBoxTitle(){
        titleLabel.setStyle("-fx-text-fill: white;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");
        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);
    }

    /**
     * Method used to fill buttons HBox.
     * */
    private void fillHBoxButtons() {

        setButtonsWidth(buttonsWidth);

        setButtonsHeight(buttonsHeight);

        setHandCursorToButtons();

        setButtonsAlignments();

        setContentsDisplay();

        settleIssueButton.setStyle("-fx-background-color: #546E7A;" +
                "-fx-text-fill: white");
        resetIssueButton.setStyle("-fx-background-color: #8BC34A;" +
                "-fx-text-fill: white");
        deleteIssueButton.setStyle("-fx-background-color: #FFCDD2;" +
                "-fx-text-fill: black");
        cancelIssueButton.setStyle("-fx-background-color: #546E7A;" +
                "-fx-text-fill: white");


        hBoxButtons.getChildren().addAll(
                settleIssueButton,
                resetIssueButton,
                deleteIssueButton,
                cancelIssueButton
        );
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.setSpacing(hBoxButtonsSpacing);
    }

    /**
     * Setter for buttons width.
     * @param width : double
     * */
    private void setButtonsWidth(double width){
        settleIssueButton.setPrefWidth(width);
        resetIssueButton.setPrefWidth(width);
        deleteIssueButton.setPrefWidth(width);
        cancelIssueButton.setPrefWidth(width);
    }

    /**
     * Setter for buttons height.
     * @param height : double
     * */
    private void setButtonsHeight(double height){
        settleIssueButton.setPrefHeight(height);
        resetIssueButton.setPrefHeight(height);
        deleteIssueButton.setPrefHeight(height);
        cancelIssueButton.setPrefHeight(height);
    }

    /**
     * Set buttons cursor to HAND.
     * */
    private void setHandCursorToButtons(){
        settleIssueButton.setCursor(Cursor.HAND);
        resetIssueButton.setCursor(Cursor.HAND);
        deleteIssueButton.setCursor(Cursor.HAND);
        cancelIssueButton.setCursor(Cursor.HAND);
    }

    /**
     * Set buttons contents alignment LEFT.
     * */
    private void setButtonsAlignments(){

        settleIssueButton.setContentDisplay(ContentDisplay.LEFT);
        resetIssueButton.setContentDisplay(ContentDisplay.LEFT);
        deleteIssueButton.setContentDisplay(ContentDisplay.LEFT);
        cancelIssueButton.setContentDisplay(ContentDisplay.LEFT);

    }

    /**
     * Set buttons contents display ENTER_LEFT.
     * */
    private void setContentsDisplay(){
        settleIssueButton.setAlignment(Pos.CENTER_LEFT);
        resetIssueButton.setAlignment(Pos.CENTER_LEFT);
        deleteIssueButton.setAlignment(Pos.CENTER_LEFT);
        cancelIssueButton.setAlignment(Pos.CENTER_LEFT);
    }


    /**
     * Method used to fill the main layout for <i>ViewIssue</i>.
     * */
    private void fillVBox(){
        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxTableView,
                hBoxButtons
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(vBoxSpacing);
        vbox.setStyle("-fx-background-color: #E39495 #4D3D10 #582E35 #C7B480 #ffa");
    }

    /**
     * Method ued to fill tableView HBox.
     * */
    @SuppressWarnings("unchecked")
    private void fillHBoxTableView(){

        initColumn();

        tableView.getColumns().addAll(
                titleColumn,
                descriptionColumn
        );
        tableView.setPrefWidth(tableViewWidth);
        tableView.setPrefHeight(tableViewHeight);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        hBoxTableView.getChildren().add(tableView);
        hBoxTableView.setAlignment(Pos.CENTER);
    }

    /**
     * Method used to initialize tableColumn items.
     * */
    private void initColumn(){
        titleColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<ModelIssue, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<ModelIssue, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getIssues().toString();

                    }
                };
            }
        });

        descriptionColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<ModelIssue, String>, ObservableValue<String>>() {
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<ModelIssue, String> param) {
                return new ObservableValueBase<String>() {
                    @Override
                    public String getValue() {
                        return param.getValue().getTypeIssue().toString();
                    }
                };
            }
        });

        PrincipalViewUtil.wrappingTableViewColumn(titleColumn);
        PrincipalViewUtil.wrappingTableViewColumn(descriptionColumn);



    }

    /**
     * Method used to show the <i></i> interface.
     * */
    public void showIssueView(){
        stage.close();
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("ISSUES");
        stage.setResizable(false);
        stage.setWidth(stageWidth);
        stage.setHeight(stageHeight);
        PrincipalViewUtil.addIcon(stage, PrincipalViewUtil.ICON_IMAGE_PATH_FOR_ISSUES);
        stage.show();
    }

    public void closeStage() {
        stage.close();
    }

    /**
     * Method used to fill tableView with items.
     * */
    public void fillTableView() {
        tableView.setItems(ControllerPrincipal.modelIssueObservableList);
    }

    /**
     * Method used to get a selected issue in the issueTableView.
     * */
    public ModelIssue getSelectedItem(){
        return tableView.getSelectionModel().getSelectedItem();
    }

    /**
     * Method used to clear selectionModel in the issueTableView.
     * */
    public void clearSelectionModel(){
        tableView.getSelectionModel().clearSelection();
    }
}
