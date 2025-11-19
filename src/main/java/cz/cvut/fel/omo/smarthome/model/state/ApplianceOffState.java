package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.Appliance;

public class ApplianceOffState implements ApplianceState {
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        System.out.println(appliance.getName() + " is turning on.");
        return new ApplianceInUseState();
    }

    @Override
    public ApplianceState turnOff(Appliance appliance) {
        System.out.println(appliance.getName() + " is already off.");
        return this;
    }

    @Override
    public ApplianceState use(Appliance appliance) {
        System.out.println(appliance.getName() + " cannot be used, it is off.");
        return this;
    }

    @Override
    public ApplianceState repair(Appliance appliance) {
        //can be repaired even if not broken, because Dad like to fiddle with electronics
        System.out.println("Repairing " + appliance.getName());
        appliance.resetUsageLifetime();
        System.out.println(appliance.getName() + " has been repaired.");
        return this; //remains off after repair
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

}