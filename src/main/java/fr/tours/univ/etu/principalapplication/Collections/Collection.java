package fr.tours.univ.etu.principalapplication.Collections;

import fr.tours.univ.etu.principalapplication.Iterators.Iterator;
import fr.tours.univ.etu.principalapplication.Iterators.IteratorInterface;
import javafx.scene.chart.BarChart;

import java.util.ArrayList;
import java.util.List;

public class Collection implements CollectionInterface {


    List<BarChart<String,Number>> list = new ArrayList<BarChart<String,Number>>();

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public IteratorInterface createIterator() {
        Iterator iterator = new Iterator();
        iterator.setCollection(this);
        return iterator;
    }

    public void addItem(BarChart<String,Number> item) {
        list.add(item);
    }
    public void removeItem(BarChart<String,Number> item) {
        list.remove(item);
    }

    public BarChart<String,Number> getItem(int index) {
        return list.get(index);
    }
}
