package fr.tours.univ.etu.principalapplication.Iterators;

import fr.tours.univ.etu.principalapplication.Collections.Collection;
import fr.tours.univ.etu.principalapplication.Collections.CollectionInterface;
import javafx.scene.chart.BarChart;

public class Iterator implements IteratorInterface{

    CollectionInterface collection;
    int index;

    @Override
    public boolean hasNext() {
        return index < collection.size();
    }

    @Override
    public boolean hasLast() {
        return index >= 0;
    }

    @Override
    public Object next() {
        if(hasNext()){
            if (collection instanceof Collection col){
                BarChart<String,Number> item = col.getItem(index);
                if (index < collection.size()-1) {
                    setIndex(++index);
                }else {
                    setIndex(0);
                }

                return (Object) item;
            }

        }else{
            return null;
        }
        return null;
    }

    @Override
    public Object last() {
        if(hasLast()){
            if (collection instanceof Collection col){
                BarChart<String,Number> item = col.getItem(index);
                if (index > 0){
                    setIndex(--index);
                }else {
                    setIndex(collection.size() - 1);
                }

                return (Object) item;
            }

        }else {
            return null;
        }
        return null;
    }

    private void setIndex(int index) {
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    protected void setCollection(CollectionInterface collection) {
        this.collection = collection;
    }
}
