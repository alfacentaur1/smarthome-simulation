package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import lombok.extern.java.Log;

@Log
public class ApplianceOffState implements ApplianceState {
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        log.info(appliance.getName() + " is turning on.");
        return new ApplianceOnState();
    }

    @Override
    public ApplianceState turnOff(Appliance appliance) {
        log.info(appliance.getName() + " is already off.");
        return this;
    }

    @Override
    public ApplianceState use(Appliance appliance) {
        log.info(appliance.getName() + " cannot be used, it is off.");
        return this;
    }

    @Override
    public ApplianceState repair(Appliance appliance) {
        log.info(appliance.getName() + " cannot be repaired while it is off and not broken.");
        return this;
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    @Override
    public boolean isOff() {
        return true;
    }

}