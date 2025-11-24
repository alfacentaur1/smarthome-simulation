package cz.cvut.fel.omo.smarthome.model.strategy;

public class PowerSavingStrategy implements PowerConsumptionStrategy {
    @Override
    public double calculateConsumption(double baseConsumption) {
        // Reduces consumption by 50% in power saving mode
//        return Math.max(1, baseConsumption / 2);
        return (baseConsumption);
    }
}