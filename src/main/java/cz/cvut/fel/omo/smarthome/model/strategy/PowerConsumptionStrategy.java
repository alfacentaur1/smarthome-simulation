package cz.cvut.fel.omo.smarthome.model.strategy;

/**
 * Interface for the Strategy pattern, defining the contract for calculating power consumption.
 * This allows appliances to switch dynamically between different consumption behaviors.
 */
public interface PowerConsumptionStrategy {
    /**
     * Calculates the power consumption based on the appliance's base rate and the current strategy logic.
     *
     * @param baseConsumption The appliance's base power consumption rate.
     * @return The calculated consumption value.
     */
    double calculateConsumption(double baseConsumption);
}