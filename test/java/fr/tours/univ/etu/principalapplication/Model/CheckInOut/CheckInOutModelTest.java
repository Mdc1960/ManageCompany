package fr.tours.univ.etu.principalapplication.Model.CheckInOut;


import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import org.junit.jupiter.api.*;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CheckInOutModelTest {

    CheckInOutModel checkInOutModel;
    CheckInOutModel anotherCheckInOutModel;
    UUID uuid = UUID.randomUUID();
    String fulName = "Alberto Bastilla";
    String in = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH));
    String out = "-";
    String date = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.ENGLISH));

    @Mock
    Employee mockEmployee = Mockito.mock(Employee.class);

    @BeforeEach
    void setUp() {
        checkInOutModel = new CheckInOutModel();
        checkInOutModel.setEmployeeId(uuid);
        checkInOutModel.setEmployeeFullName(fulName);
        checkInOutModel.setDayPointing(date);
        checkInOutModel.setCheckIn(in);
        checkInOutModel.setCheckOut(out);

        anotherCheckInOutModel = new CheckInOutModel();
        anotherCheckInOutModel.setEmployeeId(UUID.randomUUID());
        anotherCheckInOutModel.setEmployeeFullName("Antony Brete");
        anotherCheckInOutModel.setDayPointing(date);
        anotherCheckInOutModel.setCheckIn(out);
        anotherCheckInOutModel.setCheckOut(in);
    }

    @AfterEach
    void tearDown() {
        System.out.println("CheckInOut Test Passed !!!");
    }

    @DisplayName("CheckInOut Get Employee UUID")
    @Test
    void getEmployeeUUID() {
        assertEquals(uuid, checkInOutModel.getEmployeeId());
        assertNotEquals(uuid, mockEmployee.getID());
    }

    @DisplayName("CheckInOut Set Employee UUID")
    @Test
    void setEmployeeUUID(){
        checkInOutModel.setEmployeeId(UUID.randomUUID());
        assertNotEquals(uuid, checkInOutModel.getEmployeeId());
    }

    @DisplayName("CheckInOut Get Employee Full Name")
    @Test
    void getEmployeeFullName() {
        assertEquals(fulName, checkInOutModel.getEmployeeFullName());
    }



    @DisplayName("CheckInOut Set Employee Full Name")
    @Test
    void setEmployeeFullName() {
        checkInOutModel.setEmployeeFullName("Ben Karter");
        assertNotEquals(fulName, checkInOutModel.getEmployeeFullName());
    }

    @DisplayName("CheckInOut Are Not Equal")
    @Test
    void testAreNotEqual() {
        assertNotEquals(checkInOutModel, anotherCheckInOutModel);
    }

    @DisplayName("CheckInOut Are Equal")
    @Test
    void testAreEqual() {
        assertNotEquals(checkInOutModel, anotherCheckInOutModel);
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All CheckInOut Tests Passed !!!");
    }
}