package fr.tours.univ.etu.principalapplication.PrincipalUtility;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Issues.ModelIssue;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut.CheckInOutFirstModel;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Durations.EmployeeWorkDuration;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.EmployeeDetailController;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewPrincipalApp;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Control;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Callback;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;

public class PrincipalUtil {

    /**
     * Path to find Icon for our Principal Application.
     * */
    public static final String ICON_IMAGE_PATH = "/Images/iconPolytech.jpg";

    /**
     * Path to find Icon for our Principal Application.
     * */
    public static final String ICON_IMAGE_PATHS = "/Images/Polytech.png";

    /**
     * Path to find Icon for our add button.
     * */
    public static final String ADD_IMAGE_PATHS = "/Images/Add.jpeg";

    /**
     * Path to find Icon for our close button.
     * */
    public static final String CLOSE_IMAGE_PATHS = "/Images/Close.jpeg";

    /**
     * Path to find Icon for our export button.
     * */
    public static final String EXPORT_IMAGE_PATHS = "/Images/export.png";

    /**
     * Path to find Icon for our import button.
     * */
    public static final String IMPORT_IMAGE_PATHS = "/Images/import.png";

    /**
     * Path to find Icon for our reset button.
     * */
    public static final String RESET_IMAGE_PATHS = "/Images/reset.png";

    /**
     * Path to find Icon for our add button.
     * */
    public static final String PLUS_IMAGE_PATHS = "/Images/plus.png";

    /**
     * Path to find Icon for our delete button.
     * */
    public static final String DELETE_IMAGE_PATHS = "/Images/delete.png";

    /**
     * Path to find Icon for our update button.
     * */
    public static final String UPDATE_IMAGE_PATHS = "/Images/update.png";


    /**
     * Path to find Icon for our show pointing button.
     * */
    public static final String SHOW_IMAGE_PATHS = "/Images/show.png";

    /**
     * Path to find Icon for our employee detail button.
     * */
    public static final String DETAIL_IMAGE_PATHS = "/Images/info.png";


    /**
     * Path to find Icon for our settle button.
     * */
    public static final String SETTLE_IMAGE_PATHS = "/Images/settle.png";

    /**
     * Path to find Icon for our lock button.
     * */
    public static final String LOCK_IMAGE_PATHS = "/Images/lock.png";


    /**
     * Path to find Icon for our search button.
     * */
    public static final String SEARCH_IMAGE_PATHS = "/Images/search.png";

    /**
     * Path to find Icon for our save button.
     * */
    public static final String SAVE_IMAGE_PATHS = "/Images/save.png";

    /**
     * Pattern for export file name.
     * */
    public static final String EXPORT_FILE_NAME_STRING_PATTERN = "[a-zA-Z]+";



    /**
     * Formating the date with the pattern <code>dd-MM-yyyy</code> in <code>Locale.ENGLISH</code>.<br>
     * This format is used when we send Employee pointing to Principal Application.
     * */
    public static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.ENGLISH);

    public static final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH);


    public static final String SETTING = "Settings";
    public static final String EMPLOYEE = "Employee";
    public static final String DEPARTMENT = "Department";
    public static final String FIRST_VERSION_CHECK_IN_OUT = "CheckInOut First Version";
    public static final String SECOND_VERSION_CHECK_IN_OUT = "CheckInOut Second Version";
    public static final String COMPANY = "Company";
    public static final String ISSUES = "Issues";
    public static final String MANUAL_ADD_POINTING = "AddPointing";

    public static final String FIRST_VERSION_CHECK_IN_OUT_EXPORT = "Export";
    public static final String FIRST_VERSION_CHECK_IN_OUT_RESET = "Reset";
    public static final String FIRST_VERSION_CHECK_IN_OUT_IMPORT = "Import";

    public static final int ZERO = 0;
    public static final int ONE = 1;
    public static final int TWO = 2;

    public static final String DI_DEPARTMENT = "DI";
    public static final String DMS_DEPARTMENT = "DMS";
    public static final String DAE_DEPARTMENT = "DAE";

    public static final String CLOSE_POINTING = "Close Button";
    public static final String ADD_POINTING = "Add Button";

    private static final int buttonImageWidth = 25;
    private static final int buttonImageHeight = 20;

    public static Stage detailStage;


    private static BorderPane borderPane;
    private static ViewPrincipalApp viewPrincipalApp;

    private static AnchorPane anchorPane;

    private static AnchorPane detailAnchorPane;
    private static EmployeeDetailController employeeDetailController;

    public static void initPrincipalView(ControllerPrincipal controllerPrincipal) {
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(ViewPrincipalApp.class.getResource("/ViewPrincipalFxml/Principal.fxml"));
            borderPane = (BorderPane) loader.load();
            viewPrincipalApp = loader.getController();

            viewPrincipalApp.setControllerPrincipal(controllerPrincipal);

            controllerPrincipal.setViewPrincipal(viewPrincipalApp);

            viewPrincipalApp.showLogin();

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void showPrincipalView(Stage stage) {

        Scene scene = new Scene(borderPane);
        stage.setScene(scene);
        stage.setTitle("Principal Application");

        stage.show();

    }

    public static void initConnexionPrincipalView() {
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(PrincipalUtil.class.getResource("/ViewPrincipalFxml/Connexion.fxml"));
            anchorPane = (AnchorPane) loader.load();


            borderPane.setCenter(anchorPane);

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void initEmployeeDetailView() {
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(PrincipalUtil.class.getResource("/ViewPrincipalFxml/EmployeeDetail.fxml"));
            detailAnchorPane = (AnchorPane) loader.load();

            employeeDetailController = loader.getController();

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void showEmployeeDetailView(Stage stage){
        detailStage = stage;
        Scene scene = new Scene(detailAnchorPane);
        detailStage.setScene(scene);
        detailStage.setTitle("Employee Detail");
        detailStage.initStyle(StageStyle.UNDECORATED);
        detailStage.show();
    }

    public static void fillTextsField(Employee employee) {

        employeeDetailController.fillTextsFieldAndLabels(employee);

        LocalDate startDate;
        LocalDate endDate;

        ArrayList<CheckInOutFirstModel> listAllPointing = new ArrayList<>();

        EmployeeWorkDuration employeeWorkDuration = new EmployeeWorkDuration(employee);

        ArrayList<CheckInOutFirstModel> listCheckInOut = DataUtil.deserialize(DataUtil.FIRST_CHECK_IN_OUT_PATH);

        if (listCheckInOut != null && !listCheckInOut.isEmpty()) {
            for (CheckInOutFirstModel checkInOutFirstModel : listCheckInOut) {
                if (employee.getID().equals(checkInOutFirstModel.getEmployeeId())){
                    listAllPointing.add(checkInOutFirstModel);
                }
            }
        }

        if (!listAllPointing.isEmpty()) {
            startDate = LocalDate.parse(listAllPointing.getFirst().getDayPointing(),dateFormatter);
            endDate = LocalDate.parse(listAllPointing.getLast().getDayPointing(),dateFormatter);

            employeeWorkDuration.setStartDate(startDate);
            employeeWorkDuration.setEndDate(endDate);

            employeeWorkDuration.determineTotalDays();
            employeeWorkDuration.determineExpectedWorkDuration();

            employeeWorkDuration.setActualWorkDuration(getPointingTime(listAllPointing));

            employeeDetailController.fillTimeBalance(employeeWorkDuration);

        }

    }

    private static long getPointingTime(ArrayList<CheckInOutFirstModel> listCheckInOut) {

        long sum = 0;
        if (listCheckInOut.size() >= 2){
            int index;
            for (index = 0; index < listCheckInOut.size(); index += 2){

                if (index + 1 < listCheckInOut.size()){

                    if (!listCheckInOut.get(index).getCheckIn().contains("-") &&
                            !listCheckInOut.get(index+1).getCheckOut().contains("-")){
                        LocalTime inTime = LocalTime.parse(listCheckInOut.get(index).getCheckIn().replace(" ",""), timeFormatter);
                        LocalTime outTime = LocalTime.parse(listCheckInOut.get(index+1).getCheckOut().replace(" ",""), timeFormatter);

                        sum += (Duration.between(outTime,inTime).toMinutes() > 0) ?
                                Duration.between(outTime,inTime).toMinutes() : Duration.between(inTime,outTime).toMinutes();

                    }

                }
            }

        }
        return sum;
    }

    public static void closeDetail() {
        detailStage.close();
    }

    public static void setCenterBorderPane(BorderPane centerBorderPane){
        borderPane.setCenter(centerBorderPane);
    }

    public static void setCenterHBox(HBox hBox){
        borderPane.setCenter(hBox);
    }

    public static void setCenterVBox(VBox vbox) {
        borderPane.setCenter(vbox);
    }

    public static void wrappingTableViewColumn(TableColumn<ModelIssue,String> tableColumn){
        tableColumn.setCellFactory(new Callback<TableColumn<ModelIssue, String>, TableCell<ModelIssue, String>>() {
            @Override
            public TableCell<ModelIssue, String> call(TableColumn<ModelIssue, String> param) {

                return new TableCell<ModelIssue, String>() {
                    @Override
                    protected void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        Text text = new Text();

                        text.wrappingWidthProperty().bind(param.widthProperty().subtract(5));
                        text.setText(item);
                        setVisible(true);
                        setGraphic(text);
                        setPrefHeight(Control.USE_COMPUTED_SIZE);

                    }
                };

            };
        });
    }

    public static String changeIntegersToHourMinute(int hour, int minute){
        return String.format("%02d",hour)  + ":" + String.format("%02d",minute);
    }


    public static ImageView getImageView(String path){
        ImageView imageView = null;
        try{
            imageView = new ImageView(new Image(Objects.requireNonNull(PrincipalUtil.class.getResourceAsStream(path))));
            imageView.setFitHeight(buttonImageHeight);
            imageView.setFitWidth(buttonImageWidth);

        }catch (NullPointerException e){
            System.err.println("Error while loading icon : " + e.getMessage() + " : " + e.getCause());
        }
        return imageView;
    }


    /**
     * Method used to check if working times are correct.
     * @param inHour : int
     * @param outHour : int
     * @return true if working times are correct; false otherwise.
     * */
    public static boolean isWorkingTimeValid(int inHour, int outHour) {

        if (inHour > 15 && outHour <= 7) return false;
        if (inHour > 16 && outHour >= 20) return true;

        if (inHour <= 15) return inHour < outHour;
        else return false;

    }

    public static void clearCenterItem(){
        borderPane.setCenter(null);

    }


    /**
     * Add an icon on a stage.
     * @param stage Stage in which the icon will be displayed : Stage.
     * @param path Path to the icon image : String.
     * */
    public static void addIcon(Stage stage, String path){
        Platform.runLater(()->{
            try {
                stage.getIcons().add(new Image(Objects.requireNonNull(PrincipalUtil.class.getResourceAsStream(path))));
            }catch (NullPointerException e){
                System.err.println("Error while loading icon : " + e.getMessage() + " : " + e.getCause());
            }
        });
    }



}
