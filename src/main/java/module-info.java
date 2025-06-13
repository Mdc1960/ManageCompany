module fr.tours.univ.etu.principalapplication {

    requires javafx.fxml;
    requires javafx.controls;
    requires javafx.graphics;


    exports fr.tours.univ.etu.principalapplication.Controller;
    exports fr.tours.univ.etu.principalapplication.View;
    exports fr.tours.univ.etu.principalapplication.Model.Durations;
    exports fr.tours.univ.etu.principalapplication.Controller.Server;
    exports fr.tours.univ.etu.principalapplication.Controller.StatisticController;
    exports fr.tours.univ.etu.principalapplication.Model.Settings;
    exports fr.tours.univ.etu.principalapplication.MainPrincipalApp;
    exports fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage;
    exports fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataInterface;
    exports fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataManager;
    exports fr.tours.univ.etu.principalapplication.Controller.DataCenter.Decorator;
    exports fr.tours.univ.etu.principalapplication.Controller.DataCenter.FileManager;
    exports fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil;
    exports fr.tours.univ.etu.principalapplication.Model.Status;
    exports fr.tours.univ.etu.principalapplication.View.AuthenticationView;
    exports fr.tours.univ.etu.principalapplication.Model.Employee;
    exports fr.tours.univ.etu.principalapplication.Model.Department;
    exports fr.tours.univ.etu.principalapplication.Model.Company;
    exports fr.tours.univ.etu.principalapplication.Model.AddPointing;
    exports fr.tours.univ.etu.principalapplication.Model.Issues;
    exports fr.tours.univ.etu.principalapplication.Model.Export;
    exports fr.tours.univ.etu.principalapplication.Model.Exception;
    exports fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue;
    exports fr.tours.univ.etu.principalapplication.Controller.Iterators;
    exports fr.tours.univ.etu.principalapplication.Controller.Collections;
    exports fr.tours.univ.etu.principalapplication.Model.Statistics;
    exports fr.tours.univ.etu.principalapplication.Model.CheckInOut;
    exports fr.tours.univ.etu.principalapplication.View.ExternalExportView;
    exports fr.tours.univ.etu.principalapplication.View.ExportView;
    exports fr.tours.univ.etu.principalapplication.View.EmployeeDetailView;
    exports fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController;
    exports fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView;
    exports fr.tours.univ.etu.principalapplication.Controller.ExportController;
    exports fr.tours.univ.etu.principalapplication.Controller.HireInfoController;
    exports fr.tours.univ.etu.principalapplication.Model.HireInfo;
    exports fr.tours.univ.etu.principalapplication.View.HireInfoView;
    exports fr.tours.univ.etu.principalapplication.View.AllDeletedDepartmentView;
    exports fr.tours.univ.etu.principalapplication.View.AllDeletedEmployeeView;
    exports fr.tours.univ.etu.principalapplication.Controller.AllDeletedEmployeeController;
    exports fr.tours.univ.etu.principalapplication.Model.Archives;
    exports fr.tours.univ.etu.principalapplication.Controller.AllDeletedDepartmentController;





    opens fr.tours.univ.etu.principalapplication.Controller to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Durations to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.Server to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Settings to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.MainPrincipalApp to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataManager to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataInterface to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.DataCenter.FileManager to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.DataCenter.Decorator to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Status to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.AuthenticationView to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Employee to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Department to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Company to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.AddPointing to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Issues to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Export to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Exception to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.Iterators to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.Collections to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Statistics to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.CheckInOut to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.StatisticController to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.ExportController to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.EmployeeDetailView to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.ExportView to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.ExternalExportView to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.HireInfoView to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.HireInfoController to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.HireInfo to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.AllDeletedDepartmentView to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.View.AllDeletedEmployeeView to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.AllDeletedEmployeeController to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Model.Archives to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Controller.AllDeletedDepartmentController to javafx.fxml;


}