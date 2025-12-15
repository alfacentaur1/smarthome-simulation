package cz.cvut.fel.omo.smarthome.model.strategy;

import lombok.extern.java.Log;

import java.util.Random;

/**
 * Concrete implementation of {@link PowerConsumptionStrategy} representing normal operating consumption.
 * Introduces a small random chance for a power surge, doubling the consumption.
 */
@Log
public class NormalPowerStrategy implements PowerConsumptionStrategy {
    private final Random random = new Random();

    /**
     * Calculates the consumption, which is normally the base consumption,
     * but has a small chance (1%) of doubling due to a power surge.
     *
     * @param baseConsumption The appliance's base power consumption.
     * @return The calculated consumption value.
     */
    @Override
    public double calculateConsumption(double baseConsumption) {
        //1% chance of power surge doubling consumption
        if (random.nextDouble() < 0.01) {
            log.info("    ...POWER SURGE! Double power consumption detected.");
            return baseConsumption * 2;
        }
        return baseConsumption;
    }
}