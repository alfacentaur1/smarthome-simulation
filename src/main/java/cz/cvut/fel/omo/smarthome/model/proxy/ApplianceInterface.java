package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.simulation.Room;

public interface ApplianceInterface {

    void turnOn();
    void turnOff();
    void use();
    void repair();

    boolean isAvailable();
    boolean isInUse();

    int getUsageLifetime();
    void updatePowerUsageAndLifetime();

    String getName();
    Room getRoom();
}