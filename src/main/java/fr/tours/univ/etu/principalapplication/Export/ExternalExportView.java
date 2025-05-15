package fr.tours.univ.etu.principalapplication.Export;


import javafx.stage.FileChooser;

public class ExternalExportView {

    private FileChooser fileChooser;

    public ExternalExportView(String name) {
        fileChooser = new FileChooser();
        fileChooser.setTitle("External Export");
        fileChooser.setInitialFileName(name);
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("files", "*.csv"));
    }

    public ExternalExportView() {
        fileChooser = new FileChooser();
        fileChooser.setTitle("External Import");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("files", "*.csv"));
    }

    public FileChooser getFileChooser() {
        return fileChooser;
    }

}
