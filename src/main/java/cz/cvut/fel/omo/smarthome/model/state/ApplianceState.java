package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;

public interface ApplianceState {
    ApplianceState turnOn(Appliance appliance);
    ApplianceState turnOff(Appliance appliance);
    ApplianceState use(Appliance appliance);
    ApplianceState repair(Appliance appliance);

    default boolean isAvailable() {
        return false;
    }

    default boolean isInUse() {
        return false;
    }

    default boolean isBroken() {
        return false;
    }

    default boolean isOff() {
        return false;
    }
}