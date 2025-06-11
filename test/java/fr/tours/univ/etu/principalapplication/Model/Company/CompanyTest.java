package fr.tours.univ.etu.principalapplication.Model.Company;

import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class CompanyTest {

    Company company;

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

    @AfterAll
    static void tearDownAll() {
        System.out.println("All Company Tests Passed !!!");
    }
}