package fr.tours.univ.etu.principalapplication.Model.Collections;

import fr.tours.univ.etu.principalapplication.Model.Iterators.IteratorInterface;

/**
 * CollectionInterface class representing an <i>Interface</i> for a collection.
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public interface CollectionInterface {

    /**
     * Method used to return collection size.
     * @return <code>collection.size()</code> : int
     * */
    int size();

    /**
     * Method used to create an iterator for a collection.
     * @return <code>iterator</code> : IteratorInterface
     * */
    IteratorInterface createIterator();
}
