package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Employee;

import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;
import org.junit.jupiter.api.*;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    UUID uuid = UUID.randomUUID();
    String name = "Angel";
    String surname = "ZHOUA";
    String department = "DI";
    String arrivalTime = "08:15";
    String departureTime = "17:30";
    Status status = Status.SimpleEMP;

    Employee employee;
    Employee anotherEmployee;

    @BeforeEach
    void setUp() {
        employee = new Employee();
        employee.setID(uuid);
        employee.setName(name);
        employee.setSurname(surname);
        employee.setDept(department);
        employee.setArrivalTime(arrivalTime);
        employee.setDepartureTime(departureTime);
        employee.setStatus(status);

        anotherEmployee = new Employee("DMS","Albein","DHO",Status.DRH,"09:30","15:45");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Employee Test Passed !!!");
    }

    @DisplayName("Employee Information")
    @Test
    void testEmployee() {
        assertEquals(uuid, employee.getID());
        assertEquals(name, employee.getName());
        assertEquals(surname, employee.getSurname());
        assertEquals(department, employee.getDept());
        assertEquals(arrivalTime, employee.getArrivalTime());
        assertEquals(departureTime, employee.getDepartureTime());
        assertEquals(status, employee.getStatus());

        assertNotEquals(Status.DG, employee.getStatus());

        assertNotEquals(employee, anotherEmployee);
    }

    @DisplayName("Employee Test With Error")
    @Test
    void testWithError(){
        assertEquals(employee, anotherEmployee);
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All Employee Tests Passed !!!");
    }

}