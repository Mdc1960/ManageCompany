package fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataInterface;

import java.util.ArrayList;

/**
 * Interface for managing files (i.e : Save or read file).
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
public interface DataInterface {

    /**
     * Write <i>data</i> into a specific file.
     * @param <T> : Generic type.
     * @param data : T
     * @param path : String representing the path.
     * */
    <T> void write(T data, String path);

    /**
     * Read data inside a specific file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @return ArrayList
     * */
    <T> ArrayList<T> read(String path);
}
