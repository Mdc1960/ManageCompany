package fr.tours.univ.etu.principalapplication.Controller.Collections;

import fr.tours.univ.etu.principalapplication.Controller.Iterators.IteratorInterface;

/**
 * CollectionInterface class representing an <i>Interface</i> for a collection.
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
