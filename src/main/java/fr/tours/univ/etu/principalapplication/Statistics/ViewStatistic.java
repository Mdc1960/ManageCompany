package fr.tours.univ.etu.principalapplication.Statistics;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ViewStatistic {

    ControllerPrincipal controllerPrincipal;
    ControllerStatistic controllerStatistic;

    private VBox vboxRoot;
    private HBox hBoxForTitle;
    private VBox vBoxForGraph;
    private HBox hBoxForButtons;

    private Label labelTitle;
    private Button next;
    private Button back;

    private static final Stage stage = new Stage();

    public void initialize(){
        initAllContents();
        setButtonsOnActions();
    }

    private void initAllContents(){
        vboxRoot = new VBox();
        hBoxForTitle = new HBox();
        vBoxForGraph = new VBox();
        hBoxForButtons = new HBox();
        labelTitle = new Label("Employee Daily Statistic");
        next = new Button("Next");
        back = new Button("Back");

        vBoxForGraph.setAlignment(Pos.CENTER);
        vBoxForGraph.setPrefHeight(400);

        hBoxForTitle.getChildren().add(labelTitle);

        hBoxForButtons.getChildren().addAll(back,next);

        hBoxForTitle.setAlignment(Pos.CENTER);
        hBoxForButtons.setAlignment(Pos.CENTER);

        hBoxForButtons.setSpacing(50);

        vboxRoot.getChildren().addAll(hBoxForTitle, vBoxForGraph, hBoxForButtons);
        vboxRoot.setSpacing(20);
        vboxRoot.setAlignment(Pos.CENTER);
    }

    public void showStatistics(){
        Scene scene = new Scene(vboxRoot);
        stage.setScene(scene);
        stage.setTitle("Employee Daily Statistic");
        stage.setWidth(600);
        stage.setHeight(500);
        stage.show();
    }

    private void setButtonsOnActions(){
        next.setOnAction(e -> {
            controllerStatistic.takeStatisticRequest("Next");
        });

        back.setOnAction(e -> {
            controllerStatistic.takeStatisticRequest("Back");
        });
    }

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }

    public void setControllerStatistic(ControllerStatistic controllerStatistic) {
        this.controllerStatistic = controllerStatistic;
    }

    public void setBarChart(BarChart<String,Number> barChart){
        vBoxForGraph.getChildren().clear();
        vBoxForGraph.getChildren().add(barChart);
    }

    public void setLabelTitleText(String titleText){
        labelTitle.setText(titleText);
    }

}
