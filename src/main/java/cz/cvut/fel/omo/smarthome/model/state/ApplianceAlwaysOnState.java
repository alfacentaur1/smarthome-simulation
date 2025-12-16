package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import lombok.extern.java.Log;

/**
 * Concrete state representing an appliance that runs continuously (Always On).
 * <p>
 * Appliances in this state (such as a Refrigerator or Security Alarm) are designed to stay
 * active indefinitely. Unlike standard appliances, they do not transition to the
 * {@link ApplianceOffState} after being used or receiving a command to turn off.
 */
@Log
public class ApplianceAlwaysOnState extends ApplianceOnState {

    /**
     * Handles the request to turn the appliance on.
     * Since the appliance is already in an "Always On" state, this method simply
     * logs that the device is running and maintains the current state.
     *
     * @param appliance The appliance context.
     * @return This state instance, indicating no state change occurred.
     */
    @Override
    public ApplianceState turnOn(Appliance appliance) {
        log.info(appliance.getName() + " is already running (always-on device).");
        return this;
    }

    /**
     * Handles the request to turn the appliance off.
     * "Always On" appliances ignore standard turn-off commands to ensure continuous operation.
     *
     * @param appliance The appliance context.
     * @return This state instance, effectively refusing the transition to {@link ApplianceOffState}.
     */
    @Override
    public ApplianceState turnOff(Appliance appliance) {
        log.info(appliance.getName() + " cannot be turned off normally.");
        return this;
    }

    /**
     * Uses the appliance for a specific action.
     * <p>
     * Unlike the standard {@link ApplianceOnState#use(Appliance)} method, which typically
     * turns the device off after a single use, this method keeps the device in the
     * current state (On) to simulate continuous functionality (e.g., a fridge keeping food cold
     * while being opened).
     *
     * @param appliance The appliance context.
     * @return This state instance, ensuring the appliance remains on after use.
     */
    @Override
    public ApplianceState use(Appliance appliance) {
        log.info("Using " + appliance.getName() + " (continuous operation).");
        appliance.completeCurrentAction();
        appliance.setUsedThisTick(true);

        return this;
    }
}