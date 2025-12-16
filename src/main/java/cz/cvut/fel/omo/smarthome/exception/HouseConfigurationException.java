package cz.cvut.fel.omo.smarthome.exception;

public class HouseConfigurationException extends RuntimeException {
    public HouseConfigurationException(String message) {
        super(message);
    }

    public HouseConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}