module fr.tours.univ.etu.principalapplication {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;



    exports fr.tours.univ.etu.principalapplication.ControllerPrincipal;
    exports fr.tours.univ.etu.principalapplication.ViewPrincipal;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal;
    exports fr.tours.univ.etu.principalapplication.Server;
    exports fr.tours.univ.etu.principalapplication.Settings;
    exports fr.tours.univ.etu.principalapplication.MainPrincipalApp;
    exports fr.tours.univ.etu.principalapplication.AlertMessage;



    opens fr.tours.univ.etu.principalapplication.ControllerPrincipal to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ViewPrincipal to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Server to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.Settings to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.MainPrincipalApp to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.AlertMessage to javafx.fxml;
}