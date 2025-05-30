package fr.tours.univ.etu.principalapplication.Controller.DataCenter.FileManager;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataInterface.DataInterface;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.*;
import java.util.ArrayList;

/**
 * Class representing a <i>FileManager</i> which implements the interface<br>
 * <i>DataInterface</i> to performs <i>Serialization</i> and <i>Deserialization</i> tasks.<br>
 * This class is a <b><i>Singleton</i></b> one.
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class FileManager implements DataInterface {

    /**
     * BufferedInputStream to stock an <i>InputStream</i> inside a <i>Buffer</i>.
     * */
    private BufferedInputStream bufferedInputStream;

    /**
     * BufferedOutputStream to stock an <i>OutputStream</i> inside a <i>Buffer</i>.
     * */
    private BufferedOutputStream bufferedOutputStream;

    /**
     * ObjectOutputStream, an <i>out Flow</i> to write data in a file in <b><i>binary</i></b> format.
     * */
    private ObjectOutputStream objectOutputStream;

    /**
     * ObjectInputStream, an <i>input Flow</i> to read data from a file and rebuilt in the memory.
     * */
    private ObjectInputStream objectInputStream;

    /**
     * An instance of FileManager.
     * */
    private static FileManager instance;


    /**
     * Default constructor.
     * */
    private FileManager() {
    }

    /**
     * Get the unique <i>FileManager</i> instance.
     * @return instance : FileManager.
     * */
    public static FileManager getInstance() {
        if (instance == null) {
            instance = new FileManager();
        }
        return instance;
    }


    /**
     * Method used to <i>serialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param data : T.
     * @param path : String representing the path.
     * */
    @Override
    public <T> void write(T data, String path) {
        try{
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(path));
            objectOutputStream = new ObjectOutputStream(bufferedOutputStream);
            objectOutputStream.writeObject(data);
            objectOutputStream.flush();
        }catch (IOException e){
            System.err.println("Data cannot be saved : " + path + " : " + e.getMessage() + " : " + e.getCause());
        }
        /*finally {
            try{
                if (bufferedOutputStream != null && objectOutputStream != null) {
                    bufferedOutputStream.close();
                    objectOutputStream.close();
                }

            } catch (IOException e) {
                System.err.println("File cannot be closed : " + path + " : " + e.getMessage() + " : " + e.getCause());
            }

        }*/
    }

    /**
     * Close outputStream for serialisation.
     * */
    public void closeOutputStream(){
        try{
            if (bufferedOutputStream != null && objectOutputStream != null) {
                bufferedOutputStream.close();
                objectOutputStream.close();
            }

        } catch (IOException e) {
            System.err.println("File cannot be closed : " + e.getMessage() + " : " + e.getCause());
        }
    }

    /**
     * Method used to <i>deserialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @return ArrayList<T>.
     * */
    @SuppressWarnings("unchecked")
    @Override
    public <T> ArrayList<T> read(String path) {
        ArrayList<T> listData = new ArrayList<>();

        try{
            bufferedInputStream = new BufferedInputStream(new FileInputStream(path));
            objectInputStream = new ObjectInputStream(bufferedInputStream);

            listData =  (ArrayList<T>) objectInputStream.readObject();

        }catch (IOException | ClassNotFoundException e){
            System.err.println("Data cannot be loaded : " + path + " : " + e.getMessage() + " : " + e.getCause());
        }

        /*finally {
            try{
                if (bufferedInputStream != null && objectInputStream != null) {
                    bufferedInputStream.close();
                    objectInputStream.close();
                }

            } catch (IOException e) {
                System.err.println("File cannot be closed : " + path + " : " + e.getMessage() + " : " + e.getCause());
            }

        }*/

        return listData;
    }

    /**
     * Close inputStream for serialisation.
     * */
    public void closeInputStream(){
        try{
            if (bufferedInputStream != null && objectInputStream != null) {
                bufferedInputStream.close();
                objectInputStream.close();
            }

        } catch (IOException e) {
            System.err.println("File cannot be closed : " + e.getMessage() + " : " + e.getCause());
        }
    }

    /**
     * Delete all contents inside a file.
     * */
    public static void clearFile(String path){
        File file = new File(path);

        if (file.exists()){

            try(FileWriter fw = new FileWriter(file, false);
                BufferedWriter bw = new BufferedWriter(fw)) {

                bw.write("");
                bw.newLine();
                bw.flush();

            } catch (IOException e) {
                System.err.println("Error while writing file :" + path + " : " + e.getMessage());
            }

        }else{
            System.err.println("File not found !!!");
        }
    }

    /**
     * Generic method to export data inside a file.<br>
     * Check if file exists before reading from it.
     * @param <T> : Generic type
     * @param path : String
     * @param tableView : TableView<T>
     * */
    public <T> void exportDataInCsvFormat(String path, TableView<T> tableView){
        boolean isFileCreated;

        File file = new File(path);

        if (!file.exists()) {
            try{
                isFileCreated = file.createNewFile();

                if (isFileCreated) {
                    System.out.println("File created : " + path);
                }else{
                    System.err.println("File not created : " + path);
                }

            }catch (IOException e){
                System.err.println("Error while creating file :" + path + " : " + e.getMessage() + " : " + e.getCause());
            }

        }

        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file,true))){

            for (TableColumn<T,?> tableColumn : tableView.getColumns()) {
                if (!tableColumn.equals(tableView.getColumns().getLast())){
                    bufferedWriter.write(tableColumn.getText() + ",");
                }else{
                    bufferedWriter.write(tableColumn.getText());
                }
            }

            bufferedWriter.newLine();

            for (Object object : tableView.getItems()) {
                if (object instanceof CheckInOutModel check){
                    bufferedWriter.write(check.getEmployeeId() + ",");
                    bufferedWriter.write(check.getEmployeeFullName() + ",");
                    bufferedWriter.write(check.getDayPointing() + ",");
                    bufferedWriter.write(check.getCheckIn() + ",");
                    bufferedWriter.write(check.getCheckOut());
                    bufferedWriter.newLine();
                }

            }

            bufferedWriter.close();

            System.out.println("File exported in csv format : " + path);

        }catch(IOException e){
            System.err.println("Error while writing into a file :" + path + " : " + e.getMessage() + " : " + e.getCause());
        }
    }

    /**
     * Generic method to read data from a file.<br>
     * Check if file exists before reading from it.
     * @param <T> : Generic type
     * @param path : String
     * @return loadData : ArrayList<T>
     * */
    @SuppressWarnings("unchecked")
    public <T> ArrayList<T> readImportData(String path) {
        File file = new File(path);
        ArrayList<T> loadData = new ArrayList<>();

        if (file.exists()) {

            try(FileReader fr = new FileReader(file);
                BufferedReader br = new BufferedReader(fr)) {

                T string;

                while ((string = (T)br.readLine()) != null) {
                    loadData.add(string);
                }

                System.out.println("File read : " + path);

                return loadData;

            }catch (IOException e) {
                System.err.println("Error while reading file :" + path + " : " + e.getMessage());
            }

        }else{
            System.err.println("File not found : " + path);
        }

        return loadData;

    }



}
