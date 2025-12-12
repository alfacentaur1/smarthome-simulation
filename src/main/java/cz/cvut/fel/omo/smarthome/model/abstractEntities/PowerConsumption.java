package cz.cvut.fel.omo.smarthome.model.abstractEntities;

/**
 * Defines the contract for any entity capable of consuming electrical power
 * and requiring a method to calculate that consumption.
 */
public interface PowerConsumption {

    /**
     * Calculates the current power consumption based on the entity's state
     * and active consumption strategy.
     *
     * @return The calculated power consumption value (e.g., in kW/tick).
     */
    double getPowerConsumption();
}