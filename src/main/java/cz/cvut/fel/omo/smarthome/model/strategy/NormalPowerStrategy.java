package cz.cvut.fel.omo.smarthome.model.strategy;

import lombok.extern.java.Log;

import java.util.Random;
@Log
public class NormalPowerStrategy implements PowerConsumptionStrategy {
    private final Random random = new Random();

    @Override
    public double calculateConsumption(double baseConsumption) {
        //1% chance of power surge doubling consumption
//        if (random.nextDouble() < 0.01) {
//            log.info("    ...POWER SURGE! Double power consumption detected.");
//            return baseConsumption * 2;
//        }
        return baseConsumption;
    }
}