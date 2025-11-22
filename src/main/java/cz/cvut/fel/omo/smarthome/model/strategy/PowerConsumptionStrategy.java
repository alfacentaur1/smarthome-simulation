package cz.cvut.fel.omo.smarthome.model.strategy;

public interface PowerConsumptionStrategy {
    int calculateConsumption(int baseConsumption);
}