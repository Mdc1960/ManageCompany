package fr.tours.univ.etu.principalapplication.Controller.StatisticController;

import fr.tours.univ.etu.principalapplication.Model.Statistics.ModelStatistic;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

public class BarChartFactory {

    private CategoryAxis abs;
    private NumberAxis ord;
    private BarChart<String,Number> barChart;
    private ModelStatistic modelStatistic;
    private XYChart.Series<String,Number> absOrdSeries;

    private static BarChartFactory instance;

    private BarChartFactory() {}

    public static BarChartFactory getInstance() {
        if(instance == null) {
            instance = new BarChartFactory();
        }
        return instance;
    }

    public void setModelStatistic(ModelStatistic modelStatistic) {
        this.modelStatistic = modelStatistic;
    }

    public void setAbsOrdName(String abs,String ord) {
        this.abs = new CategoryAxis();
        this.ord = new NumberAxis();
        this.abs.setLabel(abs);
        this.ord.setLabel(ord);
    }

    public BarChart<String,Number> createBarChart(String fillBarStyle) {
        barChart = new BarChart<>(abs,ord);
        initSeries(fillBarStyle);
        barChart.setLegendVisible(false);
        barChart.getData().add(absOrdSeries);
        return barChart;
    }

    private void initSeries(String fillBarStyle){
        absOrdSeries = new XYChart.Series<>();

        modelStatistic.getNameAndWork().forEach((name, work)->{
            XYChart.Data<String,Number> data = new XYChart.Data<>(name,work);
            data.nodeProperty().addListener(new ChangeListener<Node>() {

                @Override
                public void changed(ObservableValue<? extends Node> observable, Node oldValue, Node newValue) {
                    if (newValue != null){
                        data.getNode().setStyle(fillBarStyle);
                    }
                }
            });
            absOrdSeries.getData().add(data);

        });
    }

}
