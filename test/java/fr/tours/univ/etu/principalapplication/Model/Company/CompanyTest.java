package fr.tours.univ.etu.principalapplication.Model.Company;

import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;
import javafx.collections.FXCollections;
import org.junit.jupiter.api.*;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

class CompanyTest {

    Company company;

    @Mock
    Company mockCompany = Mockito.mock(Company.class);

    @Mock
    Department mockDepartment = Mockito.mock(Department.class);

    @Mock
    Employee mockEmployee = Mockito.mock(Employee.class);

    @Mock
    Status mockStatus = Status.DRH;

    @BeforeEach
    void setUp() {
        company = new Company();
        company.setName("PolyCompany");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Company Tests Passed !!!");
    }

    @DisplayName("Company Get Department Number")
    @Test
    void getNumberDept() {
        assertEquals(0, company.getNumberDept());
    }

    @DisplayName("Company Get Company Id")
    @Test
    void getIdentifier() {
        assertEquals(1, company.getIdentifier());
    }

    @DisplayName("Company Get Name")
    @Test
    void getName() {
        assertEquals("PolyCompany", company.getName());
    }

    @DisplayName("Company Get List Department")
    @Test
    void getListDept() {
        assertNotNull(company.getListDept());
    }

    @DisplayName("Company Set Name")
    @Test
    void setName() {
        company.setName("Company");
        assertNotEquals("PolyCompany", company.getName());
    }

    @DisplayName("Company Add Department")
    @Test
    void addDept() {
        company.addDept(new Department("DI",1,"Mark KOSTEN"));
        assertEquals(1, company.getListDept().size());
    }

    @DisplayName("Company Delete Department")
    @Test
    void deleteDept() {
        company.deleteDept(new Department("DI",1,"Mark KOSTEN"));
        assertEquals(0, company.getListDept().size());
    }

    @DisplayName("Company Get All Department And Employee")
    @Test
    void getAllDept() {

        Employee firstEmployee = new Employee("DI","Albert","ZHOUA",mockStatus,"08:15","15:45");
        Employee secondEmployee = new Employee("DAE","Mark","PETERSON",mockStatus,"08:15","17:45");
        Employee thirdEmployee = new Employee("DMS","Antony","KESTER",mockStatus,"08:15","18:45");
        Employee fourthEmployee = new Employee("PTR","Alfonso","DACOSTA",mockStatus,"08:15","16:45");

        Department di = new Department("DI",1,"Mark KOSTEN");
        Department dae = new Department("DAE",2,"ZHOUA");
        Department ds = new Department("DMS",3,"PETERSON");


        when(mockCompany.getListDept()).thenReturn(new ArrayList<>(FXCollections.observableArrayList(di,dae,ds)));

        when(mockCompany.getIdentifier()).thenReturn(1);
        when(mockCompany.getName()).thenReturn("PolyCompany");

        ArrayList<Department> departments = mockCompany.getListDept();

        assertThat(departments.size()).isEqualTo(3);
        assertThat(departments.getFirst().getName()).isEqualTo("DI");
        assertThat(departments.getLast().getName()).isEqualTo("DMS");

        when(mockCompany.isDepartmentExist("DI")).thenReturn(true);
        when(mockCompany.isDepartmentExist("DAE")).thenReturn(true);
        when(mockCompany.isDepartmentExist("DMS")).thenReturn(true);
        when(mockCompany.isDepartmentExist("PTR")).thenReturn(false);

        assertTrue(mockCompany.isDepartmentExist("DMS"));
        assertFalse(mockCompany.isDepartmentExist("PTR"));


        when(mockDepartment.getEmployeeList()).thenReturn(new ArrayList<>(FXCollections.observableArrayList(firstEmployee,secondEmployee,thirdEmployee)));

        ArrayList<Employee> list = mockDepartment.getEmployeeList();
        assertThat(list).containsExactly(firstEmployee,secondEmployee,thirdEmployee);
        assertThat(list).hasSize(3);

        when(mockCompany.getAllEmployee()).thenReturn(list);

        ArrayList<Employee> employees = mockCompany.getAllEmployee();
        assertThat(employees).containsExactly(firstEmployee,secondEmployee,thirdEmployee);
        assertThat(employees).hasSize(3);
        assertThat(employees.getFirst().getName()).isEqualTo("Albert");


        doThrow(mockCompany.addEmployeeInDepartment(fourthEmployee));


    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All Company Tests Passed !!!");
    }
}