package fr.tours.univ.etu.principalapplication.Export;

import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;

import java.io.Serial;
import java.io.Serializable;

public class ExportModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String fileName;
    private String fileType;

    public ExportModel() {
        this.fileName = "";
        this.fileType = "";
    }

    public void setFileName(String fileName) {
        if (fileName != null && fileName.matches(PrincipalUtil.EXPORT_FILE_NAME_STRING_PATTERN)) {
            this.fileName = fileName;
        }else{
            throw new IllegalArgumentException("Invalid file name. Please provide a valid file name !!!");
        }
    }
    public String getFileName() {
        return fileName;
    }
    public void setFileType(String fileType) {
        this.fileType = fileType;
    }
    public String getFileType() {
        return fileType;
    }

    @Override
    public String toString() {
        return "ExportModel [fileName=" + fileName + ", fileType=" + fileType + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ExportModel exportModel = (ExportModel) obj;

        return fileName.equals(exportModel.fileName) && fileType.equals(exportModel.fileType);
    }

}
