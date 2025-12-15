package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.simulation.Room;

/**
 * Interface defining the essential methods for interacting with an appliance.
 * Used by the {@link ApplianceProxy} to implement controlled access and delegation.
 */
public interface ApplianceInterface {

    /** Turns the appliance on. */
    void turnOn();

    /** Turns the appliance off. */
    void turnOff();

    /** Uses the appliance (performs its primary function). */
    void use();

    /** Repairs the appliance, resetting its state and lifetime. */
    void repair();

    /**
     * Checks if the appliance is currently available for use (i.e., not broken).
     *
     * @return true if available, false otherwise.
     */
    boolean isAvailable();

    /** Updates the appliance's power consumption and checks for breakage based on usage lifetime. */
    void updatePowerUsageAndLifetime();

    /**
     * Sets a flag indicating whether the appliance was used in the current simulation tick.
     *
     * @param wasUsedThisTick The new state of the usage flag.
     */
    void setUsedThisTick(boolean wasUsedThisTick);

    /** Resets the usage flag at the start of a new simulation tick. */
    void resetWasUsedThisTick();

    /**
     * Gets the name of the appliance.
     *
     * @return The appliance's name.
     */
    String getName();

    /**
     * Gets the room where the appliance is located.
     *
     * @return The {@link Room} object.
     */
    Room getRoom();
}