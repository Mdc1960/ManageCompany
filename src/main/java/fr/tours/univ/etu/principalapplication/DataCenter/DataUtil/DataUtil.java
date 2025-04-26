package fr.tours.univ.etu.principalapplication.DataCenter.DataUtil;

import fr.tours.univ.etu.principalapplication.DataCenter.DataManager.DataManager;
import fr.tours.univ.etu.principalapplication.DataCenter.FileManager.FileManager;

import java.io.File;
import java.util.ArrayList;

/**
 * DataUtil, utility class used to <i>serialize</i> and <i>deserialize</i> data<br>
 * respectively in and from file.
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class DataUtil {

    /**
     * Path to the settings serialized file.
     * */
    public static final String SETTING_PATH = "CompanyData" + File.separator + "settings.ser";

    /**
     * Instance of DataManager.
     * */
    private static final DataManager dataManager = new DataManager(FileManager.getInstance());

    /**
     * Method used to <i>serialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param data : T.
     * @param path : String representing the path.
     * */
    public static <T> void serialize(T data,String path){
        dataManager.serialize(data,path);
    }

    /**
     * Method used to <i>deserialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @return ArrayList<T>.
     * */
    public static <T> ArrayList<T> deserialize(String path){
        return dataManager.deserialize(path);
    }
}
