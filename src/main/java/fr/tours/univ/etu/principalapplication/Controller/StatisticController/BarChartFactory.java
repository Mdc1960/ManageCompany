package fr.tours.univ.etu.principalapplication.Controller.StatisticController;

import fr.tours.univ.etu.principalapplication.Model.Statistics.ModelStatistic;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

/**
 * BarChartFactory class representing a factory to create some barChart.
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class BarChartFactory {

    /**
     * X-axis in which we will show employee UUID and full name.
     * */
    private CategoryAxis abs;

    /**
     * Y-axis in which we will display the employee work time amount.
     * */
    private NumberAxis ord;

    /**
     * Graphic representation of employee (check in/out) work time. Y = f(X).
     * */
    private BarChart<String,Number> barChart;

    /**
     * An instance of ModelStatistic.
     * <see>{@link ModelStatistic}</see>
     * */
    private ModelStatistic modelStatistic;

    /**
     * Series of values (X,Y=f(X)).
     * */
    private XYChart.Series<String,Number> absOrdSeries;

    /**
     * An instance of BarChartFactory.
     * <see>{@link BarChartFactory}</see>
     * */
    private static BarChartFactory instance;

    private BarChartFactory() {}

    /**
     * Getter for the instance.
     * @return <code>instance</code> : BarChartFactory
     * */
    public static BarChartFactory getInstance() {
        if(instance == null) {
            instance = new BarChartFactory();
        }
        return instance;
    }

    /**
     * Setter for modelStatistic.
     * @param modelStatistic : ModelStatistic
     * */
    public void setModelStatistic(ModelStatistic modelStatistic) {
        this.modelStatistic = modelStatistic;
    }

    /**
     * Setter for X-axis and Y-axis.
     * @param abs : String
     * @param ord : String
     * */
    public void setAbsOrdName(String abs,String ord) {
        this.abs = new CategoryAxis();
        this.ord = new NumberAxis();
        this.abs.setLabel(abs);
        this.ord.setLabel(ord);
    }

    /**
     * Creation of a barChart.
     * @param fillBarStyle : String
     * @return <code>barChart</code> : BarChart<String,Number>
     * */
    public BarChart<String,Number> createBarChart(String fillBarStyle) {
        barChart = new BarChart<>(abs,ord);
        initSeries(fillBarStyle);
        barChart.setLegendVisible(false);
        barChart.getData().add(absOrdSeries);
        return barChart;
    }

    /**
     * Initialize barChart series.
     * @param fillBarStyle : String
     * */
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
