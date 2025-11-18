package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.model.HouseHoldMember;

public interface ApplianceInterface {
    void turnOn();
    void turnOff();
    void use();
    void repair();
    String getName();
    int getUsageLifetime();
    void setBroken();
    void addObserver(HouseHoldMember person);
    void notifyObservers();
}