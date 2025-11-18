package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.state.ApplianceBrokenState;

public class ApplianceProxy implements ApplianceInterface {
    private final Appliance appliance;

    public ApplianceProxy(Appliance appliance) {
        this.appliance = appliance;
    }

    @Override
    public void turnOn() {
        appliance.turnOn();
    }

    @Override
    public void turnOff() {
        appliance.turnOff();
    }

    @Override
    public void use() {
        appliance.use();
        if (appliance.getUsageLifetime() <= 0) {
            System.out.println("PROXY: " + appliance.getName() + " has exceeded its lifetime and broke.");
            appliance.setState(new ApplianceBrokenState());
        }
    }

    @Override
    public void repair() {
        appliance.repair();
    }

    @Override
    public String getName() {
        return appliance.getName();
    }

    @Override
    public int getUsageLifetime() {
        return appliance.getUsageLifetime();
    }


    @Override
    public void addObserver(HouseHoldMember person) {
        //nit implemented in Appliance
    }

    @Override
    public void notifyObservers() {
        //not implemented in Appliance
    }
}