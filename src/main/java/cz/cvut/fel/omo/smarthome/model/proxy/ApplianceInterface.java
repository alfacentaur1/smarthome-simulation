package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.model.Room;

public interface ApplianceInterface {
    void turnOn();

    void turnOff();

    void use();
    boolean isAvailable();
    boolean isInUse();
    int getUsageLifetime();
    void updatePowerAndLifetimeUsage();

    void repair();

    String getName();
    Room getRoom();
}