package fr.tours.univ.etu.principalapplication.Controller.StatisticController;

import fr.tours.univ.etu.principalapplication.PrincipalUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import fr.tours.univ.etu.principalapplication.Model.Statistics.ModelStatistic;
import fr.tours.univ.etu.principalapplication.View.ViewStatistic;
import javafx.scene.chart.BarChart;
import fr.tours.univ.etu.principalapplication.Model.Collections.Collection;
import fr.tours.univ.etu.principalapplication.Model.Iterators.Iterator;
import javafx.scene.control.Alert;

import java.util.ArrayList;

public class ControllerStatistic {

    private static ControllerStatistic instance;
    private ControllerStatistic() {}

    public static ControllerStatistic getInstance() {
        if (instance == null) {
            instance = new ControllerStatistic();
        }
        return instance;
    }


    ViewStatistic viewStatistic;

    String request;

    private static final int barChartItemNumber = 4;



    private Collection collection;
    private Iterator iterator;

    public void initAndFillCollection(ModelStatistic modelStatistic, int color) {
        collection = new Collection();

        ArrayList<ModelStatistic> list = divideModelStatistics(modelStatistic);

        int counter = PrincipalUtil.ONE;

        for (ModelStatistic ms : list) {

            BarChartFactory barChartFactory = BarChartFactory.getInstance();

            barChartFactory.setModelStatistic(ms);
            barChartFactory.setAbsOrdName("Employee Name","Employees Work Time (hours) : " + counter);

            switch (color){
                case PrincipalUtil.ZERO:
                    collection.addItem(barChartFactory.createBarChart("-fx-bar-fill:Orange"));
                    break;
                case PrincipalUtil.ONE:
                    collection.addItem(barChartFactory.createBarChart("-fx-bar-fill:Green"));
                    break;
                case PrincipalUtil.TWO:
                    collection.addItem(barChartFactory.createBarChart("-fx-bar-fill:red"));
                    break;
                default:
                    break;
            }

            counter++;
        }

        iterator = (Iterator)collection.createIterator();

    }

    public void setTitleForLabel(String title) {
        viewStatistic.setLabelTitleText(title);
    }

    private void setRequest(String request) {
        this.request = request;
    }

    public void setViewStatistic(ViewStatistic viewStatistic) {
        this.viewStatistic = viewStatistic;
    }

    public void takeStatisticRequest(String request) {
        setRequest(request);
        manageRequest();
    }

    private void manageRequest() {
        switch (request) {
            case "Next":
                goNext();
                System.out.println("Next request");
                break;
            case "Back":
                goBack();
                System.out.println("Back request");
                break;
            default:
                break;
        }
    }


    private void goBack() {
        if (iterator.hasLast()){
            try{
                viewStatistic.setBarChart((BarChart)iterator.last());
            }catch (PrincipalException e){
                AlertMessage.setAlert(Alert.AlertType.WARNING,"BarChart Error",null,e.getMessage());
            }

        }
    }

    private void goNext() {
        if (iterator.hasNext()) {
            try{
                viewStatistic.setBarChart((BarChart)iterator.next());
            }catch (PrincipalException e){
                AlertMessage.setAlert(Alert.AlertType.WARNING,"BarChart Error",null,e.getMessage());
            }

        }
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setIterator(Iterator iterator) {
        this.iterator = iterator;
    }

    private ArrayList<ModelStatistic> divideModelStatistics(ModelStatistic modelStatistic) {
        ArrayList<ModelStatistic> modelStatistics = new ArrayList<>();

        ModelStatistic modelStatisticForBarChart = new ModelStatistic();

        int index = 0;

        for (String name : modelStatistic.getNameAndWork().keySet()){
            modelStatisticForBarChart.add(name,modelStatistic.getNameAndWork().get(name));
            index++;
            if (index == barChartItemNumber){
                modelStatistics.add(modelStatisticForBarChart);
                modelStatisticForBarChart = new ModelStatistic();
                index = PrincipalUtil.ZERO;
            }
        }

        if (!modelStatisticForBarChart.getNameAndWork().isEmpty()) {
            modelStatistics.add(modelStatisticForBarChart);
        }

        return modelStatistics;

    }

}
