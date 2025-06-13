package fr.tours.univ.etu.principalapplication.Controller.Iterators;

import fr.tours.univ.etu.principalapplication.Controller.Collections.Collection;
import fr.tours.univ.etu.principalapplication.Controller.Collections.CollectionInterface;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.scene.chart.BarChart;

/**
 * Iterator class representing an iterator for a collection. This class<br>
 * implements <i>IteratorInterface</i>.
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
public class Iterator implements IteratorInterface{

    /**
     * An instance of <i>CollectionInterface</i>.<br>
     * */
    CollectionInterface collection;

    /**
     * Index for collection items.
     * */
    int index;

    /**
     * Method used to check if there is a next item inside a collection.
     * @return <code>true</code> if there is a next item (<code>index collection.size()</code>); <code>false</code> otherwise
     * */
    @Override
    public boolean hasNext() {
        return index < collection.size();
    }

    /**
     * Method used to check if there is a last item inside a collection.
     * @return <code>true</code> if there is a last item (<code>index > 0 </code>); <code>false</code> otherwise
     * */
    @Override
    public boolean hasLast() {
        return index >= PrincipalViewUtil.ZERO;
    }

    /**
     * Method used to return the next item inside a collection.
     * @return <code>item</code> : Object
     * */
    @Override
    public Object next() {
        if(hasNext()){
            if (collection instanceof Collection col){
                if (col.size() > PrincipalViewUtil.ZERO){
                    BarChart<String,Number> item = col.getItem(index);
                    if (index < collection.size()- PrincipalViewUtil.ONE) {
                        setIndex(++index);
                    }else {
                        setIndex(PrincipalViewUtil.ZERO);
                    }

                    return (Object) item;
                }

            }

        }else{
            return null;
        }
        return null;
    }

    /**
     * Method used to return the last item inside a collection.
     * @return <code>item</code> : Object
     * */
    @Override
    public Object last() {
        if(hasLast()){
            if (collection instanceof Collection col){
                if (col.size() > PrincipalViewUtil.ZERO) {
                    BarChart<String,Number> item = col.getItem(index);
                    if (index > PrincipalViewUtil.ZERO){
                        setIndex(--index);
                    }else {
                        setIndex(collection.size() - PrincipalViewUtil.ONE);
                    }

                    return (Object) item;
                }

            }

        }else {
            return null;
        }
        return null;
    }

    /**
     * Setter for index.
     * @param index : int
     * */
    private void setIndex(int index) {
        this.index = index;
    }

    /**
     * Getter for index.
     * @return <code>index</code> : int
     * */
    public int getIndex() {
        return index;
    }

    /**
     * Setter for collection.
     * @param collection : CollectionInterface
     * */
    public void setCollection(CollectionInterface collection) {
        this.collection = collection;
    }
}
