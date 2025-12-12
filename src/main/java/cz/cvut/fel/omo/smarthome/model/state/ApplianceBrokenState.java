package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import lombok.extern.java.Log;

/**
 * Concrete state representing an appliance that is currently broken.
 * In this state, the appliance cannot be used or turned on/off.
 */
@Log
public class ApplianceBrokenState implements ApplianceState {
    /**
     * Appliance is broken and cannot be turned on.
     *
     * @param appliance The appliance context.
     * @return This state instance.
     */
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        log.info(appliance.getName() + " is broken and cannot be turned on.");
        return this;
    }

    /**
     * Appliance is broken, effectively already off.
     *
     * @param appliance The appliance context.
     * @return This state instance.
     */
    @Override
    public ApplianceState turnOff(Appliance appliance) {
        log.info(appliance.getName() + " is broken. It is effectively off.");
        return this;
    }

    /**
     * Appliance is broken and cannot be used.
     *
     * @param appliance The appliance context.
     * @return This state instance.
     */
    @Override
    public ApplianceState use(Appliance appliance) {
        log.info(appliance.getName() + " is broken and cannot be used.");
        return this;
    }

    /**
     * Repairs the appliance, transitioning it back to the {@link ApplianceOffState}.
     * Resets the usage lifetime.
     *
     * @param appliance The appliance context.
     * @return A new {@link ApplianceOffState} instance.
     */
    @Override
    public ApplianceState repair(Appliance appliance) {
        log.info("Repairing " + appliance.getName());
        appliance.resetUsageLifetime();
        log.info(appliance.getName() + " has been repaired.");
        return new ApplianceOffState();
    }
}