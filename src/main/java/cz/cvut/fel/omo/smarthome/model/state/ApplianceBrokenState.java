package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.Appliance;

public class ApplianceBrokenState implements ApplianceState {
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        System.out.println(appliance.getName() + " is broken and cannot be turned on.");
        return this;
    }

    @Override
    public ApplianceState turnOff(Appliance appliance) {
        System.out.println(appliance.getName() + " is broken. It is effectively off.");
        return this;
    }

    @Override
    public ApplianceState use(Appliance appliance) {
        System.out.println(appliance.getName() + " is broken and cannot be used.");
        return this;
    }

    @Override
    public ApplianceState repair(Appliance appliance) {
        System.out.println("Repairing " + appliance.getName());
        appliance.resetUsageLifetime();
        System.out.println(appliance.getName() + " has been repaired.");
        return new ApplianceOffState();
    }

    @Override
    public boolean isBroken(){
        return true;
    }
}