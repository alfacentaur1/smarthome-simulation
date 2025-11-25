package cz.cvut.fel.omo.smarthome.model.strategy;

public interface PowerConsumptionStrategy {
    double calculateConsumption(double baseConsumption);
}