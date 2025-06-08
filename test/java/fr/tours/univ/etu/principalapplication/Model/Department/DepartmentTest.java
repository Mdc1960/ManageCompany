package fr.tours.univ.etu.principalapplication.Model.Department;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {

    Department department;
    Department anotherDepartment;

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
        getName();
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
        getId();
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
        getResponsible();
    }

    @DisplayName("Department Are Not Equal")
    @Test
    void testAreNotEqual() {
        assertNotEquals(department, anotherDepartment);
    }

    @DisplayName("Department Are Equal")
    @Test
    void testAreEqual() {
        assertEquals(anotherDepartment, department);
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All Department Tests Passed !!!");
    }
}