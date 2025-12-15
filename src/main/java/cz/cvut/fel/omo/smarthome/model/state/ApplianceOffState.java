package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import lombok.extern.java.Log;

/**
 * Concrete state representing an appliance that is currently off.
 */
@Log
public class ApplianceOffState implements ApplianceState {
    /**
     * Turns the appliance on, transitioning to {@link ApplianceOnState}.
     *
     * @param appliance The appliance context.
     * @return A new {@link ApplianceOnState} instance.
     */
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        log.info(appliance.getName() + " is turning on.");
        return new ApplianceOnState();
    }

    /**
     * Appliance is already off, so the state remains the same.
     *
     * @param appliance The appliance context.
     * @return This state instance.
     */
    @Override
    public ApplianceState turnOff(Appliance appliance) {
        log.info(appliance.getName() + " is already off.");
        return this;
    }

    /**
     * Appliance cannot be used while it is off.
     *
     * @param appliance The appliance context.
     * @return This state instance.
     */
    @Override
    public ApplianceState use(Appliance appliance) {
        log.info(appliance.getName() + " cannot be used, it is off.");
        return this;
    }

    /**
     * Appliance cannot be repaired unless it is in the broken state.
     *
     * @param appliance The appliance context.
     * @return This state instance.
     */
    @Override
    public ApplianceState repair(Appliance appliance) {
        log.info(appliance.getName() + " cannot be repaired while it is off and not broken.");
        return this;
    }
}