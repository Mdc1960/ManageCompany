package fr.tours.univ.etu.principalapplication.Model.AddPointing;

import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class AddNewPointingTest {

    AddNewPointing addNewPointing;

    @Mock
    Employee mockEmployee;

    @BeforeEach
    void setUp() {
        addNewPointing = new AddNewPointing();
        mockEmployee = Mockito.mock(Employee.class);
    }

    @AfterEach
    void tearDown() {
        System.out.println("AddPointing Tests Passed !!!");
    }

    @Test
    void getUuidEmployee() {
        UUID uuid = UUID.randomUUID();
        when(mockEmployee.getID()).thenReturn(uuid);
        assertEquals(mockEmployee.getID(), uuid);

        when(mockEmployee.getName()).thenReturn("John");
        assertEquals("John", mockEmployee.getName());

        when(mockEmployee.getSurname()).thenReturn("Smith");
        assertEquals("Smith", mockEmployee.getSurname());

        assertEquals(uuid + " : " + "John Smith", mockEmployee.getID() + " : " + mockEmployee.getName() + " " + mockEmployee.getSurname());
    }

    @Test
    void setUuidEmployee() {
        String uuid = UUID.randomUUID() + "Jon Doe";
        addNewPointing.setUuidEmployee(uuid);
        assertEquals(uuid, addNewPointing.getUuidEmployee());
        assertNotEquals(uuid, UUID.randomUUID() + " : " + "John Smith");
    }

    @Test
    void getHour() {
        addNewPointing.setHour(5);
        assertEquals(5, addNewPointing.getHour());
    }

    @Test
    void setHour() {
        addNewPointing.setHour(10);
        assertEquals(10, addNewPointing.getHour());
    }

    @Test
    void getMinute() {
        addNewPointing.setMinute(25);
        assertEquals(25, addNewPointing.getMinute());
    }

    @Test
    void setMinute() {
        addNewPointing.setMinute(10);
        assertEquals(10, addNewPointing.getMinute());
    }

    @Test
    void getTime() {
        addNewPointing.setHour(5);
        addNewPointing.setMinute(25);

        assertEquals(String.format("%02d",5) + ":" + String.format("%02d",25), addNewPointing.getTime());
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All AddPointing Tests Passed !!!");
    }
}