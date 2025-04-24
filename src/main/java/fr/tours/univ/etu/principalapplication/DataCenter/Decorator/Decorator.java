package fr.tours.univ.etu.principalapplication.DataCenter.Decorator;

import fr.tours.univ.etu.principalapplication.DataCenter.DataInterface.DataInterface;
import fr.tours.univ.etu.principalapplication.DataCenter.FileManager.FileManager;

import java.util.ArrayList;

public abstract class Decorator implements DataInterface {

    private FileManager fileManager;

    public Decorator(FileManager fileManager) {
        setFileManager(fileManager);
    }

    @Override
    public <T> void write(T data, String path){
        fileManager.write(data, path);
    }

    @Override
    public <T> ArrayList<T> read(String path){
        return fileManager.read(path);
    }


    private void setFileManager(FileManager fileManager){
        this.fileManager = fileManager;
    }
}
