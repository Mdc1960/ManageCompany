package fr.tours.univ.etu.principalapplication.Controller.Iterators;

/**
 * IteratorInterface class representing an <i>Interface</i> for an iterator.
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
public interface IteratorInterface {

    /**
     * Method used to check if there is a next item inside a collection.
     * @return <code>true</code> if there is a next item; <code>false</code> otherwise
     * */
    boolean hasNext();

    /**
     * Method used to check if there is a last item inside a collection.
     * @return <code>true</code> if there is a last item; <code>false</code> otherwise
     * */
    boolean hasLast();

    /**
     * Method used to return the next item inside a collection.
     * @return <code>item</code> : Object
     * */
    Object next();

    /**
     * Method used to return the last item inside a collection.
     * @return <code>item</code> : Object
     * */
    Object last();
}
