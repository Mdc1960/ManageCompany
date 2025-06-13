package fr.tours.univ.etu.principalapplication.Controller.DataCenter.Decorator;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataInterface.DataInterface;

import java.util.ArrayList;

/**
 * Decorator, an abstract class which implements <i>DataInterface</i><br> and use it
 * in order to write in a file or read from a file.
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
public abstract class Decorator implements DataInterface {

    /**
     * Instance of <i>DataInterface</i>
     * */
    protected DataInterface dataInterface;

    /**
     * Comfort constructor used to instantiate subclasses.<br>
     * This class use <i>DataInterface</i> interface which performs all the<br>
     * tasks. i.e : save data or read data.
     * @param dataInterface : DataInterface.
     * */
    public Decorator(DataInterface dataInterface) {
        setDataInterface(dataInterface);
    }

    /**
     * Write <i>data</i> into a specific file.
     * @param <T> : Generic type.
     * @param data : T
     * @param path : String representing the path.
     * */
    @Override
    public <T> void write(T data, String path){
        dataInterface.write(data, path);
    }

    /**
     * Read data inside a specific file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @return ArrayList
     * */
    @Override
    public <T> ArrayList<T> read(String path){
        return dataInterface.read(path);
    }


    /**
     * Setter for dataInterface (<i>DataInterface</i>).
     * @param dataInterface : DataInterface
     * */
    private void setDataInterface(DataInterface dataInterface){
        this.dataInterface = dataInterface;
    }
}
