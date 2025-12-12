package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;

/**
 * Interface for the State pattern, defining the contract for all possible states of an {@link Appliance}.
 * Each method returns the next state after the action is attempted.
 */
public interface ApplianceState {
    /**
     * Attempts to turn the appliance on.
     *
     * @param appliance The appliance context.
     * @return The resulting state.
     */
    ApplianceState turnOn(Appliance appliance);

    /**
     * Attempts to turn the appliance off.
     *
     * @param appliance The appliance context.
     * @return The resulting state.
     */
    ApplianceState turnOff(Appliance appliance);

    /**
     * Attempts to use the appliance.
     *
     * @param appliance The appliance context.
     * @return The resulting state.
     */
    ApplianceState use(Appliance appliance);

    /**
     * Attempts to repair the appliance.
     *
     * @param appliance The appliance context.
     * @return The resulting state.
     */
    ApplianceState repair(Appliance appliance);
}