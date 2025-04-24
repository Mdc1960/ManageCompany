package fr.tours.univ.etu.principalapplication.DataCenter.FileManager;

import fr.tours.univ.etu.principalapplication.DataCenter.DataInterface.DataInterface;

import java.io.*;
import java.util.ArrayList;

public class FileManager implements DataInterface {

    private BufferedInputStream bufferedInputStream;
    private BufferedOutputStream bufferedOutputStream;

    private ObjectOutputStream objectOutputStream;
    private ObjectInputStream objectInputStream;

    private FileManager() {
    }

    private static FileManager instance;

    public static FileManager getInstance() {
        if (instance == null) {
            instance = new FileManager();
        }
        return instance;
    }



    @Override
    public <T> void write(T data, String path) {
        try{
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(path));
            objectOutputStream = new ObjectOutputStream(bufferedOutputStream);
            objectOutputStream.writeObject(data);
            objectOutputStream.flush();
        }catch (IOException e){
            System.err.println("Data cannot be saved : " + e.getMessage() + " : " + e.getCause());
        }
        finally {
            try{
                if (bufferedOutputStream != null && objectOutputStream != null) {
                    bufferedOutputStream.close();
                    objectOutputStream.close();
                }

            } catch (IOException e) {
                System.err.println("File cannot be closed : " + e.getMessage() + " : " + e.getCause());
            }

        }
    }

    @Override
    public <T> ArrayList<T> read(String path) {
        ArrayList<T> listData = new ArrayList<>();

        try{
            bufferedInputStream = new BufferedInputStream(new FileInputStream(path));
            objectInputStream = new ObjectInputStream(bufferedInputStream);

            listData =  (ArrayList<T>) objectInputStream.readObject();

        }catch (IOException | ClassNotFoundException e){
            System.err.println("Data cannot be loaded : " + e.getMessage() + " : " + e.getCause());
        }

        finally {
            try{
                if (bufferedInputStream != null && objectInputStream != null) {
                    bufferedInputStream.close();
                    objectInputStream.close();
                }

            } catch (IOException e) {
                System.err.println("File cannot be closed : " + e.getMessage() + " : " + e.getCause());
            }

        }

        return listData;
    }
}
