package cz.cvut.fel.omo.smarthome.model.strategy;

import lombok.extern.java.Log;


/**
 * Concrete implementation of {@link PowerConsumptionStrategy} representing normal operating consumption.
 * Introduces a small random chance for a power surge, doubling the consumption.
 */
@Log
public class NormalPowerStrategy implements PowerConsumptionStrategy {

    /**
     * Calculates the consumption, which is the base consumption.
     *
     * @param baseConsumption The appliance's base power consumption.
     * @return The calculated consumption value.
     */
    @Override
    public double calculateConsumption(double baseConsumption) {
        return baseConsumption;
    }
}