package cz.cvut.fel.omo.smarthome.model.strategy;

public class ExpensiveHoursStrategy implements ElectricityPricingStrategy {
    private static final double PRICE_PER_UNIT = 0.5; // Example price for expensive hours

    @Override
    public double calculateElectricityPrice() {
        return PRICE_PER_UNIT;
    }
}