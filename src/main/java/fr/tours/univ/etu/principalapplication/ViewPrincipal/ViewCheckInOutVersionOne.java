package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut.CheckInOut;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.UUID;

public class ViewCheckInOutVersionOne {

    private VBox vbox;
    private HBox hBoxTitle;
    private HBox hBoxTableView;
    private HBox hBoxButtons;

    private Label titleLabel;
    private TableView<CheckInOut> tableView;

    private TableColumn<CheckInOut, UUID> employeeId;
    private TableColumn<CheckInOut, String> employeeFullName;
    private TableColumn<CheckInOut, String> checkInOutDay;
    private TableColumn<CheckInOut, String> checkIn;
    private TableColumn<CheckInOut, String> checkOut;

    private Button export;
    private Button cancel;

    public void initialize(){

    }


}
