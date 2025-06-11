package fr.tours.univ.etu.principalapplication.Model.Settings;

import java.io.Serial;
import java.io.Serializable;

/**
 * Class representing <i>SettingModel</i> used to stock user input from <i>SettingsView</i>.<br>
 * This class implements the interface <i>Serializable</i>.
 *
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class ModelSettings implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * String representing IP address.
     * */
    private String ipAddress;

    /**
     * Integer representing Port number.
     * */
    private int port;

    /**
     * Default constructor.
     * */
    public ModelSettings() {}

    /**
     * Getter for IP address.
     * @return String representing an IP address.
     * */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * Setter for IP address.
     * @param ipAddress : String representing an IP address.
     * */
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    /**
     * Getter for Port.
     * @return Integer representing a Port number.
     * */
    public int getPort() {
        return port;
    }

    /**
     * Setter for Port number.
     * @param port : Integer representing a Port number.
     * */
    public void setPort(int port) {
        this.port = port;
    }

    /**
     * Transform SettingsModel <i>Object</i> to a String.
     * */
    @Override
    public String toString() {
        return "Settings [ipAddress=" + ipAddress + ", port=" + port + "]\n";
    }

    /**
     * Method use to compare two SettingsModel.
     * @return <code>true</code> if there are same, <code>false</code> otherwise
     * */
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ModelSettings settings = (ModelSettings) obj;

        return ipAddress.equals(settings.ipAddress) && port == settings.port;
    }
}
