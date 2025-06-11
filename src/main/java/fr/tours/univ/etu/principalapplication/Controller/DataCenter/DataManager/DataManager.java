package fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataManager;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataInterface.DataInterface;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.Decorator.Decorator;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.FileManager.FileManager;
import javafx.scene.control.TableView;

import java.util.ArrayList;

/**
 * Class used to <b><i>Serialize</i></b> and <b><i>Deserialize</i></b> data.<br>
 * This class <i>extends</i> the abstract class <i>Decorator</i>.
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
public class DataManager extends Decorator {

    /**
     * Comfort constructor to instantiate <i>DataManager</i>.<br>
     * This class use <i>FileManager</i> class which performs all the<br>
     * tasks. i.e : save data or read data.
     * @param dataInterface : FileManager.
     * */
    public DataManager(DataInterface dataInterface) {
        super(dataInterface);
    }

    /**
     * Method used to <i>serialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param data : T.
     * @param path : String representing the path.
     * */
    public <T> void serialize(T data,String path){
        this.write(data,path);
        System.out.println("Data Serialized : " + path);
    }

    /**
     * Method used to <i>deserialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @return ArrayList
     * */
    public <T> ArrayList<T> deserialize(String path){
        return this.read(path);
    }

    /**
     * Method used to <i>export</i> data in a specific <code>csv</code> file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @param tableView : TableView
     * */
    public <T> void exportInCsvFormat(String path, TableView<T> tableView){
        if (this.dataInterface instanceof FileManager fileManager){
            fileManager.exportDataInCsvFormat(path,tableView);
        }
    }

    /**
     * Method used to <i>import</i> data from a specific <code>csv</code> file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @return ArrayList
     * */
    public <T> ArrayList<T> readImportData(String path){
        if (this.dataInterface instanceof FileManager fileManager){
            return fileManager.readImportData(path);
        }
        return new ArrayList<>();
    }

    /**
     * Close inputStream for serialisation.
     * */
    public void closeInputStream(){
        if (this.dataInterface instanceof FileManager fileManager){
            fileManager.closeInputStream();
        }
    }

    /**
     * Close outputStream for serialisation.
     * */
    public void closeOutputStream(){
        if (this.dataInterface instanceof FileManager fileManager){
            fileManager.closeOutputStream();
        }
    }

}
