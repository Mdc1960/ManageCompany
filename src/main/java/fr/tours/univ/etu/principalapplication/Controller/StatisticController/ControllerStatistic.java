package fr.tours.univ.etu.principalapplication.Controller.StatisticController;

import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import fr.tours.univ.etu.principalapplication.Model.Statistics.ModelStatistic;
import fr.tours.univ.etu.principalapplication.View.ViewStatistic;
import javafx.scene.chart.BarChart;
import fr.tours.univ.etu.principalapplication.Controller.Collections.Collection;
import fr.tours.univ.etu.principalapplication.Controller.Iterators.Iterator;
import javafx.scene.control.Alert;

import java.util.ArrayList;

/**
 * ControllerStatistic class representing a controller manage ViewStatistic barChart.<br>
 * This class is a <i>Singleton</i> one.
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class ControllerStatistic {

    /**
     * An instance of ControllerStatistic.
     * <see>{@link ControllerStatistic}</see>
     * */
    private static ControllerStatistic instance;

    private ControllerStatistic() {}

    /**
     * Getter for instance.
     * @return <code>instance</code> : ControllerStatistic
     * */
    public static ControllerStatistic getInstance() {
        if (instance == null) {
            instance = new ControllerStatistic();
        }
        return instance;
    }

    /**
     * An instance of ViewStatistic.
     * <see>viewStatistic</see> : ViewStatistic
     * */
    ViewStatistic viewStatistic;

    /**
     * Request from viewStatistic.
     * */
    String request;

    /**
     * Number of employee check in/out in barChart.
     * */
    private static final int barChartItemNumber = 4;


    /**
     * An instance of Collection.
     * <see>{@link Collection}</see>
     * */
    private Collection collection;

    /**
     * An instance of Iterator.
     * <see>{@link Iterator}</see>
     * */
    private Iterator iterator;

    /**
     * Method used to initialize and fill collection with barChart.
     * @param modelStatistic : ModelStatistic
     * @param color : int
     * */
    public void initAndFillCollection(ModelStatistic modelStatistic, int color) {
        collection = new Collection();

        ArrayList<ModelStatistic> list = divideModelStatistics(modelStatistic);

        int counter = PrincipalViewUtil.ONE;

        for (ModelStatistic ms : list) {

            BarChartFactory barChartFactory = BarChartFactory.getInstance();

            barChartFactory.setModelStatistic(ms);
            barChartFactory.setAbsOrdName("Employee Name","Employees Work Time (hours) : " + counter);

            switch (color){
                case PrincipalViewUtil.ZERO:
                    collection.addItem(barChartFactory.createBarChart("-fx-bar-fill:Orange"));
                    break;
                case PrincipalViewUtil.ONE:
                    collection.addItem(barChartFactory.createBarChart("-fx-bar-fill:Green"));
                    break;
                case PrincipalViewUtil.TWO:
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

    /**
     * Take request from viewStatistic.
     * @param request : String
     * */
    public void takeStatisticRequest(String request) {
        setRequest(request);
        manageRequest();
    }

    /**
     * Manage request from viewStatistic.
     * */
    private void manageRequest() {
        switch (request) {
            case PrincipalViewUtil.ITERATOR_NEXT:
                goNext();
                System.out.println("Next request");
                break;
            case PrincipalViewUtil.ITERATOR_BACK:
                goBack();
                System.out.println("Back request");
                break;
            default:
                break;
        }
    }


    /**
     * Method used to iterate back the iterator.
     * */
    private void goBack() {
        if (iterator.hasLast()){
            try{
                viewStatistic.setBarChart((BarChart)iterator.last());
            }catch (PrincipalException e){
                AlertMessage.setAlert(Alert.AlertType.WARNING,"BarChart Error",null,e.getMessage());
            }

        }
    }

    /**
     * Method used to iterate next the iterator.
     * */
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

    /**
     * Divide all employee pointing into category. Each category has four items.
     * @param modelStatistic : ModelStatistic
     * */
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
                index = PrincipalViewUtil.ZERO;
            }
        }

        if (!modelStatisticForBarChart.getNameAndWork().isEmpty()) {
            modelStatistics.add(modelStatisticForBarChart);
        }

        return modelStatistics;

    }

}
