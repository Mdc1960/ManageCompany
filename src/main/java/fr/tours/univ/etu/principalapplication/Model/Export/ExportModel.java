package fr.tours.univ.etu.principalapplication.Model.Export;

import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;

import java.io.Serial;
import java.io.Serializable;

/**
 * ExportModel class representing <i>Export</i> data model.
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class ExportModel implements Serializable {

    /**
     * Serial ID.
     * */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * File name.
     * */
    private String fileName;

    /**
     * File type i.e : <code>.csv</code>, <code>.ser</code>.
     * */
    private String fileType;

    /**
     * Default constructor.
     * */
    public ExportModel() {
        this.fileName = "";
        this.fileType = "";
    }

    /**
     * Setter for <code>fileName</code>.
     * @param fileName : String
     * @throws IllegalArgumentException if the file name doesn't match the pattern [a-zA-Z]+
     * */
    public void setFileName(String fileName) {
        if (fileName != null && fileName.matches(PrincipalViewUtil.EXPORT_FILE_NAME_STRING_PATTERN)) {
            this.fileName = fileName;
        }else{
            throw new IllegalArgumentException("Invalid file name. Please provide a valid file name !!!");
        }
    }

    /**
     * Getter for fileName.
     * @return {@code fileName} : String
     * */
    public String getFileName() {
        return fileName;
    }

    /**
     * Setter for file type.
     * @param fileType : String
     * */
    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    /**
     * Getter for file type.
     * @return {@code fileType} : String
     * */
    public String getFileType() {
        return fileType;
    }

    /**
     * Transform an instance of <i><b>ExportModel</b></i> into a string.
     * @return {@code ExportModel.toString()} : String
     * */
    @Override
    public String toString() {
        return "ExportModel [fileName=" + fileName + ", fileType=" + fileType + "]";
    }

    /**
     * Compare two instances of <i><b>ExportModel</b></i>.
     * @param obj : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ExportModel exportModel = (ExportModel) obj;

        return fileName.equals(exportModel.fileName) && fileType.equals(exportModel.fileType);
    }

}
