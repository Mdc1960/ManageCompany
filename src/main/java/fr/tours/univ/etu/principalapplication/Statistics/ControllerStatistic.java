package fr.tours.univ.etu.principalapplication.Statistics;

import javafx.scene.chart.BarChart;
import fr.tours.univ.etu.principalapplication.Collections.Collection;
import fr.tours.univ.etu.principalapplication.Iterators.Iterator;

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



    private Collection collection;
    private Iterator iterator;

    public void initAndFillCollection() {
        collection = new Collection();

        ModelStatistic modelStatistic = new ModelStatistic();

        modelStatistic.add("Albert",5);
        modelStatistic.add("Mark",9);
        modelStatistic.add("Clemence",8);
        modelStatistic.add("Kaer",7);

        ModelStatistic modelStatisticBis = new ModelStatistic();

        modelStatisticBis.add("Jean",6);
        modelStatisticBis.add("Cristian",3);
        modelStatisticBis.add("Adou",4);
        modelStatisticBis.add("Kou",2);

        BarChartFactory barChartFactory = BarChartFactory.getInstance();

        barChartFactory.setModelStatisticBis(modelStatistic);
        barChartFactory.setAbsOrdName("Employee Name","Employee Work Time");

        collection.addItem(barChartFactory.createBarChart("-fx-bar-fill:Green"));

        barChartFactory.setModelStatisticBis(modelStatisticBis);
        barChartFactory.setAbsOrdName("Employee Name","Employee Work Time");

        collection.addItem(barChartFactory.createBarChart("-fx-bar-fill:Green"));



        iterator = (Iterator)collection.createIterator();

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
            viewStatistic.setBarChart((BarChart)iterator.last());
        }
    }

    private void goNext() {
        if (iterator.hasNext()) {
            viewStatistic.setBarChart((BarChart)iterator.next());
        }
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setIterator(Iterator iterator) {
        this.iterator = iterator;
    }

}
