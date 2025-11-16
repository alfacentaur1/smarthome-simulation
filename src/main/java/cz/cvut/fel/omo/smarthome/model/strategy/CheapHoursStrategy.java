package cz.cvut.fel.omo.smarthome.model.strategy;

    public class CheapHoursStrategy implements ElectricityPricingStrategy {
        private static final double PRICE_PER_UNIT = 0.1; // Example price for cheap hours

        @Override
        public double calculateElectricityPrice() {
            return PRICE_PER_UNIT;
        }
    }