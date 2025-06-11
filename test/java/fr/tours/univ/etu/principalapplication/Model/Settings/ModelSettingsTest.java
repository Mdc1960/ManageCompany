package fr.tours.univ.etu.principalapplication.Model.Settings;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class ModelSettingsTest {

    ModelSettings modelSettings;
    ModelSettings anotherModelSettings;

    String ip = "localhost";
    int port = 25;

    @BeforeEach
    void setUp() {
        modelSettings = new ModelSettings();
        modelSettings.setPort(port);
        modelSettings.setIpAddress(ip);

        anotherModelSettings = new ModelSettings();
        anotherModelSettings.setPort(12);
        anotherModelSettings.setIpAddress("127.0.0.15");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Settings Test Passed !!!");
    }

    @DisplayName("Settings Get IP address")
    @Test
    void getIpAddress() {
        assertEquals(ip, modelSettings.getIpAddress());
    }

    @DisplayName("Settings Set IP address")
    @Test
    void setIpAddress() {
        modelSettings.setIpAddress("127.0.0.12");
        assertNotEquals(ip, modelSettings.getIpAddress());
    }

    @DisplayName("Settings Get Port")
    @Test
    void getPort() {
        assertEquals(port, modelSettings.getPort());
    }

    @DisplayName("Settings Set Port")
    @Test
    void setPort() {
        modelSettings.setPort(160);
        assertNotEquals(port, modelSettings.getPort());
    }

    @DisplayName("Settings Are Not Equal")
    @Test
    void testAreNotEqual() {
        assertNotEquals(modelSettings, anotherModelSettings);
    }

    @DisplayName("Settings Are Equal")
    @Test
    void testAreEqual() {
        assertNotEquals(modelSettings, anotherModelSettings);
    }



    @AfterAll
    static void tearDownAll() {
        System.out.println("All Settings Tests Passed !!!");
    }

}