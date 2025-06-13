package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Employee;

import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;
import javafx.collections.FXCollections;
import org.junit.jupiter.api.*;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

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

    @Mock
    Status mockStatus = Status.DRH;

    @Mock
    Department mockDepartment = Mockito.mock(Department.class);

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

        assertNotEquals(mockStatus, employee.getStatus());
    }

    @DisplayName("Employee Test With Error")
    @Test
    void testWithError(){
        assertNotEquals(employee, anotherEmployee);
    }

    @DisplayName("Fill Department With Employees")
    @Test
    void fillDepartmentWithEmployees(){

        Employee firstEmployee = new Employee("DI","Albert","ZHOUA",mockStatus,"08:15","15:45");
        Employee secondEmployee = new Employee("DAE","Mark","PETERSON",mockStatus,"08:15","17:45");
        Employee thirdEmployee = new Employee("DMS","Antony","KESTER",mockStatus,"08:15","18:45");

        when(mockDepartment.getEmployeeList()).thenReturn(new ArrayList<>(FXCollections.observableArrayList(firstEmployee,secondEmployee,thirdEmployee)));

        ArrayList<Employee> list = mockDepartment.getEmployeeList();
        assertThat(list).containsExactly(firstEmployee,secondEmployee,thirdEmployee);
        assertThat(list).hasSize(3);

        Employee e = mockDepartment.getEmployeeList().getFirst();

        assertThat(e).isEqualTo(firstEmployee);

    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All Employee Tests Passed !!!");
    }

}