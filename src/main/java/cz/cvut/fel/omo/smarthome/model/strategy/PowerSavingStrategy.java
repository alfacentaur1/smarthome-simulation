package cz.cvut.fel.omo.smarthome.model.strategy;

/**
 * Concrete implementation of {@link PowerConsumptionStrategy} representing power-saving mode.
 * Reduces the base consumption by 50% while ensuring a minimum consumption value.
 */
public class PowerSavingStrategy implements PowerConsumptionStrategy {
    /**
     * Calculates the consumption by reducing the base consumption by 50%.
     * Ensures the consumption is at least 0.1 to simulate minimal standby power.
     *
     * @param baseConsumption The appliance's base power consumption.
     * @return The calculated, reduced consumption value.
     */
    @Override
    public double calculateConsumption(double baseConsumption) {
        //reduces consumption by 50% in power saving mode
        return Math.max(0.1, baseConsumption / 2);
    }
}