package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.simulation.Room;

public interface ApplianceInterface {

    void turnOn();
    void turnOff();
    void use();
    void repair();

    boolean isAvailable();

    void updatePowerUsageAndLifetime();

    void setUsedThisTick(boolean wasUsedThisTick);

    void resetWasUsedThisTick();

    String getName();

    Room getRoom();
}