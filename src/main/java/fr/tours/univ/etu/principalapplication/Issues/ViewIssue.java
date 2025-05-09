package fr.tours.univ.etu.principalapplication.Issues;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Callback;

/**
 * ViewIssue class used to show <i>Error</i> about <i>Employee</i> and <i>Department</i>
 *
 * @author SUPER CODEURS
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
    public static final Stage stage = new Stage();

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
     * Attribute for tableView : <i>TableView<ModelIssue></i>
     * */
    private TableView<ModelIssue> tableView;

    /**
     * Attribute for titleColumn : <i>TableColumn<ModelIssue, String></i>
     * */
    private TableColumn<ModelIssue, String> titleColumn;

    /**
     * Attribute for descriptionColumn : <i>TableColumn<ModelIssue, String></i>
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
        titleLabel = new Label("ISSUE MANAGEMENT");
        tableView = new TableView<>();
        titleColumn = new TableColumn<>("ISSUE TITLE");
        descriptionColumn = new TableColumn<>("DESCRIPTION");
        settleIssueButton = new Button("Settle");
        resetIssueButton = new Button("Reset");
        deleteIssueButton = new Button("Delete");
        cancelIssueButton = new Button("Cancel");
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
        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);
    }

    /**
     * Method used to fill buttons HBox.
     * */
    private void fillHBoxButtons(){
        hBoxButtons.getChildren().addAll(
                settleIssueButton,
                resetIssueButton,
                deleteIssueButton,
                cancelIssueButton
        );
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.setSpacing(50);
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
        vbox.setSpacing(10);
    }

    /**
     * Method ued to fill tableView HBox.
     * */
    private void fillHBoxTableView(){

        initColumn();

        tableView.getColumns().addAll(
                titleColumn,
                descriptionColumn
        );
        tableView.setPrefWidth(500);
        tableView.setPrefHeight(300);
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

        PrincipalUtil.wrappingTableViewColumn(titleColumn);
        PrincipalUtil.wrappingTableViewColumn(descriptionColumn);



    }

    /**
     * Method used to show the <i></i> interface.
     * */
    public void showIssueView(){
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("ISSUES");
        stage.setResizable(false);
        stage.setWidth(600);
        stage.setHeight(450);
        stage.show();
    }

    /**
     * Method used to fill tableView with items.
     * */
    public void fillTableView(ObservableList<ModelIssue> modelIssueObservableList) {
        tableView.setItems(modelIssueObservableList);
    }
}
