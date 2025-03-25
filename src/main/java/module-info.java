module fr.tours.univ.etu.principalapplication {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;


    exports fr.tours.univ.etu.principalapplication.ControllerPrincipal;
    exports fr.tours.univ.etu.principalapplication.ViewPrincipal;
    exports fr.tours.univ.etu.principalapplication.ModelsPrincipal;



    opens fr.tours.univ.etu.principalapplication.ControllerPrincipal to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ViewPrincipal to javafx.fxml;
    opens fr.tours.univ.etu.principalapplication.ModelsPrincipal to javafx.fxml;
}