package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import lombok.extern.java.Log;

/**
 * Concrete state representing an appliance that is currently on.
 */
@Log
public class ApplianceOnState implements ApplianceState {

    /**
     * Appliance is already on, so the state remains the same.
     *
     * @param appliance The appliance context.
     * @return This state instance.
     */
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        log.info(appliance.getName() + " is already on.");
        return this;
    }

    /**
     * Turns the appliance off, transitioning to {@link ApplianceOffState}.
     *
     * @param appliance The appliance context.
     * @return A new {@link ApplianceOffState} instance.
     */
    @Override
    public ApplianceState turnOff(Appliance appliance) {
        log.info(appliance.getName() + " is turning off.");
        return new ApplianceOffState();
    }

    /**
     * Attempts to use the appliance. If its usage lifetime expires, it transitions
     * to {@link ApplianceBrokenState}. Otherwise, it completes the action and
     * transitions to {@link ApplianceOffState}.
     *
     * @param appliance The appliance context.
     * @return The next state (Broken or Off).
     */
    @Override
    public ApplianceState use(Appliance appliance) {
        log.info("Using " + appliance.getName());
        if (appliance.getUsageLifetime() <= 0) {
            log.info(appliance.getName() + " broke!");
            return new ApplianceBrokenState();
        }
        log.info(appliance.getName() + " finished using.");
        appliance.completeCurrentAction();
        appliance.setUsedThisTick(true);
        return new ApplianceOffState(); //return to Off state
    }

    /**
     * Appliance cannot be repaired while it is on.
     *
     * @param appliance The appliance context.
     * @return This state instance.
     */
    @Override
    public ApplianceState repair(Appliance appliance) {
        log.info(appliance.getName() + " cannot be repaired while it is on.");
        return this;
    }
}