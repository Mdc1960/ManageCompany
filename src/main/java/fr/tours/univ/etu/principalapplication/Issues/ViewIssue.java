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

public class ViewIssue {

    ControllerPrincipal controllerPrincipal;

    private static final Stage stage = new Stage();

    private VBox vbox;
    private HBox hBoxTitle;
    private HBox hBoxTableView;
    private HBox hBoxButtons;

    private Label titleLabel;

    private TableView<ModelIssue> tableView;
    private TableColumn<ModelIssue, String> titleColumn;
    private TableColumn<ModelIssue, String> descriptionColumn;

    private Button settleIssueButton;
    private Button resetIssueButton;
    private Button deleteIssueButton;
    private Button cancelIssueButton;

    public void initialize() {
        initContent();
        fillHBoxTitle();
        fillHBoxTableView();
        fillHBoxButtons();
        setButtonsOnAction();
        fillVBox();
    }

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }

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

    private void fillHBoxTitle(){
        hBoxTitle.getChildren().add(titleLabel);
        hBoxTitle.setAlignment(Pos.CENTER);
    }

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

    private void fillVBox(){
        vbox.getChildren().addAll(
                hBoxTitle,
                hBoxTableView,
                hBoxButtons
        );
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(10);
    }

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

    public void showIssueView(){
        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("ISSUES");
        stage.setResizable(false);
        stage.setWidth(600);
        stage.setHeight(450);
        stage.show();
    }

    public void fillTableView(ObservableList<ModelIssue> modelIssueObservableList) {
        tableView.setItems(modelIssueObservableList);
    }
}
