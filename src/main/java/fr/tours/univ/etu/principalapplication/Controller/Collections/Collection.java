package fr.tours.univ.etu.principalapplication.Controller.Collections;

import fr.tours.univ.etu.principalapplication.Controller.Iterators.Iterator;
import fr.tours.univ.etu.principalapplication.Controller.Iterators.IteratorInterface;
import javafx.scene.chart.BarChart;

import java.util.ArrayList;
import java.util.List;

/**
 * Collection class representing a collection for <i>BarChart</i>. This class implements<br>
 * <i>CollectionInterface</i>.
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
public class Collection implements CollectionInterface {

    /**
     * List to carry some BarChart.
     * */
    List<BarChart<String,Number>> list = new ArrayList<BarChart<String,Number>>();

    /**
     * Method used to return list size.
     * @return <code>collection.size()</code> : int
     * */
    @Override
    public int size() {
        return list.size();
    }

    /**
     * Method used to create an iterator for our <code>list</code>.
     * @return <code>iterator</code> : IteratorInterface
     * */
    @Override
    public IteratorInterface createIterator() {
        Iterator iterator = new Iterator();
        iterator.setCollection(this);
        return iterator;
    }

    /**
     * Add item to our <code>list</code>.
     * @param item : BarChart
     * */
    public void addItem(BarChart<String,Number> item) {
        list.add(item);
    }

    /**
     * Remove item from our <code>list</code>.
     * @param item : BarChart
     * */
    public void removeItem(BarChart<String,Number> item) {
        list.remove(item);
    }

    /**
     * Get an item in a specific position.
     * @param index : int
     * @return <code>item</code> : BarChart
     * */
    public BarChart<String,Number> getItem(int index) {
        return list.get(index);
    }
}
