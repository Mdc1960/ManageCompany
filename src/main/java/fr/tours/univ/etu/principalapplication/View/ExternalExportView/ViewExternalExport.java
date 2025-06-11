package fr.tours.univ.etu.principalapplication.View.ExternalExportView;


import javafx.stage.FileChooser;

/**
 * ExternalExportView class used to show export or import dialog pane.
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class ViewExternalExport {

    /**
     * FileChooser used to open the dialog pane.
     * */
    private FileChooser fileChooser;

    /**
     * Comfort constructor.
     * @param name : String
     * */
    public ViewExternalExport(String name) {
        fileChooser = new FileChooser();
        fileChooser.setTitle("External Export");
        fileChooser.setInitialFileName(name);
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("files", "*.csv"));
    }

    /**
     * Default constructor.
     * */
    public ViewExternalExport() {
        fileChooser = new FileChooser();
        fileChooser.setTitle("External Import");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("files", "*.csv"));
    }

    /**
     * Getter for fileChooser.
     * @return <code>fileChooser</code> : FileChooser
     * */
    public FileChooser getFileChooser() {
        return fileChooser;
    }

}
