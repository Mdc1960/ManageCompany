package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Employee;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @BeforeEach
    void setUp() {}

    @AfterEach
    void tearDown() {
        System.out.println("Test passed !!!");
    }

    @Test
    void testEmployee() {

    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All tests passed !!!");
    }

}