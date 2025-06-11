package fr.tours.univ.etu.principalapplication.MainPrincipalApp;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.service.query.PointQuery;

import java.util.ArrayList;


class MainPrincipalAppTest extends ApplicationTest {

    MainPrincipalApp principalApp;
    ArrayList<Department> listOfDepartments;

    @BeforeEach
    void setUp() {
        listOfDepartments = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);
    }

    @AfterEach
    void tearDown() {
        System.out.println("Principal Application Test Passed !!!");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All Principal Application Tests Passed !!!");
    }

    @Override
    public void start(Stage stage) {
        principalApp = new MainPrincipalApp();
        principalApp.start(stage);
    }

    @DisplayName("Principal Application")
    @Test
    void testPrincipalApplication() {

        try{
            Thread.sleep(500);
            clickOn("#usernameController");
            write("admin");
            Thread.sleep(500);
            clickOn("#passwordController");
            write("admin");
            Thread.sleep(500);
            clickOn("#validateButton");
            Thread.sleep(500);
            clickOn("#departmentButton");
            Thread.sleep(500);
            clickOn("#employeeButton");
            Thread.sleep(500);
            clickOn("#versionCheckInOut");
            Thread.sleep(500);
            clickOn("#checkInOut");
            Thread.sleep(500);
            clickOn("#company");
            Thread.sleep(500);
            clickOn("Annuler");
            Thread.sleep(500);
            clickOn("#settingsButton");
            Thread.sleep(500);
            clickOn("#openConnexion");
            Thread.sleep(500);
            clickOn("OK");
            Thread.sleep(500);

            clickOn("#cancel");
            Thread.sleep(500);
            clickOn("#addPointingButton");
            Thread.sleep(500);
            clickOn("Close");
            Thread.sleep(500);
            clickOn("#departmentButton");
            Thread.sleep(500);

            clickOn("Add Départment");
            Thread.sleep(500);
            clickOn("OK");
            Thread.sleep(500);
            clickOn("#TextId");
            Thread.sleep(500);
            write(String.valueOf(listOfDepartments.size() + 1));
            Thread.sleep(500);
            clickOn("#TextName");
            Thread.sleep(500);
            write("FAC");
            Thread.sleep(500);
            clickOn("#ComboResponsible");
            Thread.sleep(500);
            clickOn("Alberto Bastialla");
            Thread.sleep(500);
            clickOn("Add Départment");
            Thread.sleep(500);
            clickOn("Update Départment");
            Thread.sleep(500);
            clickOn("OK");
            Thread.sleep(500);

            clickOn("Delete Départment");
            Thread.sleep(500);
            clickOn("OK");
            clickOn("Show Employee List");
            Thread.sleep(500);
            clickOn("OK");
            Thread.sleep(500);

            clickOn("FAC");
            Thread.sleep(500);
            clickOn("Delete Départment");
            Thread.sleep(500);
            clickOn("OK");
            Thread.sleep(500);





        } catch (InterruptedException e) {
            System.err.println("Thread Error : " + e.getMessage() + e.getCause());
        }

    }
  
}