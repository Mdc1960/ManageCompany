package fr.tours.univ.etu.principalapplication.View;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import fr.tours.univ.etu.principalapplication.Controller.StatisticController.ControllerStatistic;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * ViewStatistic class representing a view to display employee check in/out<br>
 * barChart.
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
public class ViewStatistic {

    /**
     * An instance of ControllerPrincipal.
     * */
    ControllerPrincipal controllerPrincipal;

    /**
     * An instance of ControllerStatistic.
     * */
    ControllerStatistic controllerStatistic;

    /**
     * View contents.
     * */
    private VBox vboxRoot;
    private HBox hBoxForTitle;
    private VBox vBoxForGraph;
    private HBox hBoxForButtons;

    private Label labelTitle;
    private Label labelGraph;
    private Button next;
    private Button back;

    private static final Stage stage = new Stage();

    /**
     * Values used to configure view contents.
     * */
    private static final int vBoxForGraphHeight = 400;

    private static final int hBoxForButtonsSpacing = 700;

    private static final int vboxRootSpacing = 20;

    private static final int stageWidth = 900;
    private static final int stageHeight = 550;

    /**
     * Method used to initialize ViewStatic.
     * */
    public void initialize(){
        initAllContents();
        setButtonsOnActions();
    }

    /**
     * Method used to initialize all content in ViewStatic.
     * */
    private void initAllContents(){
        vboxRoot = new VBox();
        hBoxForTitle = new HBox();
        vBoxForGraph = new VBox();
        hBoxForButtons = new HBox();
        labelTitle = new Label("Employee Daily Statistic");
        labelGraph = new Label("CLICK ON A BUTTON TO SEE THE GRAPH");

        next = new Button("", PrincipalViewUtil.getImageView(PrincipalViewUtil.NEXT_IMAGE_PATHS));
        back = new Button("", PrincipalViewUtil.getImageView(PrincipalViewUtil.BACK_IMAGE_PATHS));

        next.setStyle("-fx-background-color: transparent;" +
                "-fx-text-fill: white");

        back.setStyle("-fx-background-color: transparent;" +
                "-fx-text-fill: white");

        labelGraph.setStyle("-fx-text-fill: white;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");

        labelTitle.setStyle("-fx-text-fill: black;" +
                "-fx-font-family: Consolas;" +
                "-fx-font-size: 25px");


        next.setCursor(Cursor.HAND);
        back.setCursor(Cursor.HAND);

        labelGraph.setAlignment(Pos.CENTER);

        vBoxForGraph.setAlignment(Pos.CENTER);
        vBoxForGraph.setPrefHeight(vBoxForGraphHeight);
        vBoxForGraph.getChildren().add(labelGraph);

        hBoxForTitle.getChildren().add(labelTitle);

        hBoxForButtons.getChildren().addAll(back,next);

        hBoxForTitle.setAlignment(Pos.CENTER);
        hBoxForButtons.setAlignment(Pos.CENTER);

        hBoxForButtons.setSpacing(hBoxForButtonsSpacing);

        vboxRoot.getChildren().addAll(hBoxForTitle, vBoxForGraph, hBoxForButtons);
        vboxRoot.setSpacing(vboxRootSpacing);
        vboxRoot.setAlignment(Pos.CENTER);
        vboxRoot.setStyle("-fx-background-color: #E0A088 #E39495 #4D3D10 #582E35 #C7B480 #ffa");
    }

    /**
     * Method used to display ViewStatic interface.
     * */
    public void showStatistics(){
        stage.close();
        Scene scene = new Scene(vboxRoot);
        stage.setScene(scene);
        stage.setTitle("Employee Daily Statistic");
        stage.setWidth(stageWidth);
        stage.setHeight(stageHeight);
        PrincipalViewUtil.addIcon(stage, PrincipalViewUtil.ICON_IMAGE_PATH);
        stage.show();
    }

    /**
     * Method used to setOnAction all buttons. This method delegate the tasks to <code>controllerStatistic</code>.
     * */
    private void setButtonsOnActions(){
        next.setOnAction(e -> {
            controllerStatistic.takeStatisticRequest("Next");
        });

        back.setOnAction(e -> {
            controllerStatistic.takeStatisticRequest("Back");
        });
    }

    /**
     * Setter for controllerStatistic.
     * @param controllerPrincipal : ControllerPrincipal
     * */
    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }

    /**
     * Setter for controllerStatistic.
     * @param controllerStatistic : ControllerStatistic
     * */
    public void setControllerStatistic(ControllerStatistic controllerStatistic) {
        this.controllerStatistic = controllerStatistic;
    }

    /**
     * Setter for barChart.
     * @param barChart : BarChart
     * */
    public void setBarChart(BarChart<String,Number> barChart){

        if (barChart != null){
            vBoxForGraph.getChildren().clear();
            vBoxForGraph.getChildren().add(barChart);
        }else{
            throw new PrincipalException("Impossible to display the graph, there is no employee pointing yet.");
        }

    }

    /**
     * Add title to titleLabel.
     * @param titleText : String
     * */
    public void setLabelTitleText(String titleText){
        labelTitle.setText(titleText);
    }

}
