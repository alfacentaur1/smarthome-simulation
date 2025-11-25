package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import lombok.extern.java.Log;

@Log
public class ApplianceBrokenState implements ApplianceState {
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        log.info(appliance.getName() + " is broken and cannot be turned on.");
        return this;
    }

    @Override
    public ApplianceState turnOff(Appliance appliance) {
        log.info(appliance.getName() + " is broken. It is effectively off.");
        return this;
    }

    @Override
    public ApplianceState use(Appliance appliance) {
        log.info(appliance.getName() + " is broken and cannot be used.");
        return this;
    }

    @Override
    public ApplianceState repair(Appliance appliance) {
        log.info("Repairing " + appliance.getName());
        appliance.resetUsageLifetime();
        log.info(appliance.getName() + " has been repaired.");
        return new ApplianceOffState();
    }

    @Override
    public boolean isBroken() {
        return true;
    }
}