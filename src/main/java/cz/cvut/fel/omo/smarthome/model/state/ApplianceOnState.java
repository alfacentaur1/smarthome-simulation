package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.Appliance;

public class ApplianceOnState implements ApplianceState {

    @Override
    public ApplianceState turnOn(Appliance appliance) {
        System.out.println(appliance.getName() + " is already on.");
        return this;
    }

    @Override
    public ApplianceState turnOff(Appliance appliance) {
        System.out.println(appliance.getName() + " is turning off.");
        return new ApplianceOffState();
    }

    @Override
    public ApplianceState use(Appliance appliance) {
        System.out.println("Using " + appliance.getName());
        appliance.setState(new ApplianceInUseState()); //temporarily set to InUse
        if (appliance.getUsageLifetime() <= 0) {
            System.out.println(appliance.getName() + " broke!");
            return new ApplianceBrokenState();
        }
        System.out.println(appliance.getName() + " finished using.");
        appliance.completeCurrentAction();
        return new ApplianceOffState(); //return to Off state
    }

    @Override
    public ApplianceState repair(Appliance appliance) {
        System.out.println(appliance.getName() + " cannot be repaired while it is on.");
        return this;
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}
