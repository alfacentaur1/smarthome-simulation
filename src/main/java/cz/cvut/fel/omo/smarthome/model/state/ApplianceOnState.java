package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import lombok.extern.java.Log;

@Log
public class ApplianceOnState implements ApplianceState {

    @Override
    public ApplianceState turnOn(Appliance appliance) {
        log.info(appliance.getName() + " is already on.");
        return this;
    }

    @Override
    public ApplianceState turnOff(Appliance appliance) {
        log.info(appliance.getName() + " is turning off.");
        return new ApplianceOffState();
    }

    @Override
    public ApplianceState use(Appliance appliance) {
        log.info("Using " + appliance.getName());
        appliance.setState(new ApplianceInUseState()); //temporarily set to InUse
        if (appliance.getUsageLifetime() <= 0) {
            log.info(appliance.getName() + " broke!");
            return new ApplianceBrokenState();
        }
        log.info(appliance.getName() + " finished using.");
        appliance.completeCurrentAction();
        return new ApplianceOffState(); //return to Off state
    }

    @Override
    public ApplianceState repair(Appliance appliance) {
        log.info(appliance.getName() + " cannot be repaired while it is on.");
        return this;
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}
