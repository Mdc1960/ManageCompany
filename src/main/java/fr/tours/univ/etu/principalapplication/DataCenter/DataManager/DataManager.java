package fr.tours.univ.etu.principalapplication.DataCenter.DataManager;

import fr.tours.univ.etu.principalapplication.DataCenter.DataInterface.DataInterface;
import fr.tours.univ.etu.principalapplication.DataCenter.Decorator.Decorator;
import fr.tours.univ.etu.principalapplication.DataCenter.FileManager.FileManager;

import java.util.ArrayList;

public class DataManager extends Decorator {

    public DataManager(FileManager fileManager) {
        super(fileManager);
    }

    public <T> void serialize(T data,String path){
        this.write(data,path);
        System.out.println("Data Serialized !!!");
    }

    public <T> ArrayList<T> deserialize(String path){
        return this.read(path);
    }
}
