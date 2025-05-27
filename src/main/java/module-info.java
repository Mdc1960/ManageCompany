module fr.tours.univ.etu.principalapplication {

    requires javafx.fxml;
    requires javafx.controls;
    requires javafx.graphics;


    exports fr.tours.univ.etu.principalapplication.ControllerPrincipal;
    exports fr.tours.univ.etu.principalapplication.ViewPrincipal;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal.Durations;
    exports fr.tours.univ.etu.principalapplication.Server;
    exports fr.tours.univ.etu.principalapplication.Settings;
    exports fr.tours.univ.etu.principalapplication.MainPrincipalApp;
    exports fr.tours.univ.etu.principalapplication.AlertMessage;
    exports fr.tours.univ.etu.principalapplication.DataCenter.DataInterface;
    exports fr.tours.univ.etu.principalapplication.DataCenter.DataManager;
    exports fr.tours.univ.etu.principalapplication.DataCenter.Decorator;
    exports fr.tours.univ.etu.principalapplication.DataCenter.FileManager;
    exports fr.tours.univ.etu.principalapplication.DataCenter.DataUtil;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal.Status;
    exports fr.tours.univ.etu.principalapplication.Connexion;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal.Employee;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal.Department;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal.Company;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal.AddPointing;
    exports fr.tours.univ.etu.principalapplication.Issues;
    exports fr.tours.univ.etu.principalapplication.Export;
    exports fr.tours.univ.etu.principalapplication.Exception;
    exports fr.tours.univ.etu.principalapplication.CheckInOutIssue;
    exports fr.tours.univ.etu.principalapplication.Iterators;
    exports fr.tours.univ.etu.principalapplication.Collections;
    exports fr.tours.univ.etu.principalapplication.Statistics;
    exports fr.tours.univ.etu.principalapplication.CheckInOutIssue.PointigIncident;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut;





    opens fr.tours.univ.etu.principalapplication.ControllerPrincipal to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ViewPrincipal to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal.Durations to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Server to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Settings to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.MainPrincipalApp to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.AlertMessage to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.DataCenter.DataManager to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.DataCenter.DataInterface to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.DataCenter.FileManager to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.DataCenter.Decorator to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.DataCenter.DataUtil to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal.Status to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Connexion to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal.Employee to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal.Department to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal.Company to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal.AddPointing to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Issues to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Export to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Exception to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Iterators to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Collections to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Statistics to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.CheckInOutIssue to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.CheckInOutIssue.PointigIncident to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut to javafx.fxml;


}