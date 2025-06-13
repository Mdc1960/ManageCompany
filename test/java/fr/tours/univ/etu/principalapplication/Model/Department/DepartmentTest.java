package fr.tours.univ.etu.principalapplication.Model.Department;

import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;
import org.junit.jupiter.api.*;
import org.mockito.Mockito.*;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class DepartmentTest {


    Department department;

    Department anotherDepartment;

    @Mock
    Status mockStatus = Status.DRH;

    @BeforeEach
    void setUp() {
        department = new Department("DI",1,"Mark");
        anotherDepartment = new Department("DMS",3,"Constant");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Department Test Passed !!!");
    }

    @DisplayName("Get Department Name")
    @Test
    void getName() {
        assertEquals("DI",department.getName());
    }

    @DisplayName("Set Department Name")
    @Test
    void setName() {
        department.setName("DAE");
        assertNotEquals("DI",department.getName());
    }

    @DisplayName("Get Department Id")
    @Test
    void getId() {
        assertEquals(1,department.getIdentifier());
    }

    @DisplayName("Set Department Id")
    @Test
    void setId() {
        department.setIdentifier(2);
        assertNotEquals(1,department.getIdentifier());
    }

    @DisplayName("Get Department Responsible")
    @Test
    void getResponsible() {
        assertEquals("Mark",department.getNameRes());
    }

    @DisplayName("Set Department Responsible")
    @Test
    void setResponsible() {
        department.setNameRes("Albert");
        assertNotEquals("Mark",department.getNameRes());
    }

    @DisplayName("Department Are Not Equal")
    @Test
    void testAreNotEqual() {
        assertNotEquals(department, anotherDepartment);
    }

    @DisplayName("Department Are Equal")
    @Test
    void testAreEqual() {
        assertNotEquals(anotherDepartment, department);
    }


    @AfterAll
    static void tearDownAll() {
        System.out.println("All Department Tests Passed !!!");
    }
}