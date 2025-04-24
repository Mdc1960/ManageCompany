package fr.tours.univ.etu.principalapplication.DataCenter.DataUtil;

import fr.tours.univ.etu.principalapplication.DataCenter.DataManager.DataManager;
import fr.tours.univ.etu.principalapplication.DataCenter.FileManager.FileManager;

import java.io.File;
import java.util.ArrayList;

public class DataUtil {

    public static final String SETTING_PATH = "CompanyData" + File.separator + "settings.ser";

    private static final DataManager dataManager = new DataManager(FileManager.getInstance());

    public static <T> void serialize(T data,String path){
        dataManager.serialize(data,path);
    }

    public static <T> ArrayList<T> deserialize(String path){
        return dataManager.deserialize(path);
    }
}
