package fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView;

import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.CheckInOutIssue;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/***/
public class ViewCheckInOutIssue {
    private TableView<CheckInOutIssue> tableViewPointingIssue;
    private TableColumn<CheckInOutIssue,String> columnUUIDFullName;
    private TableColumn<CheckInOutIssue, String> columnDate;
    private TableColumn<CheckInOutIssue, String> columnDescription;

}
