package cz.cvut.fel.omo.smarthome.model.proxy;

    import cz.cvut.fel.omo.smarthome.model.Appliance;
    import cz.cvut.fel.omo.smarthome.model.Room;
    import cz.cvut.fel.omo.smarthome.model.state.ApplianceBrokenState;
    import cz.cvut.fel.omo.smarthome.model.strategy.ElectricityPricingStrategy;
    import lombok.Getter;

    @Getter
    public class ApplianceProxy implements ApplianceInterface {
        @Getter
        private final Appliance appliance;
        private int totalEnergyConsumed = 0;

        public ApplianceProxy(Appliance appliance) {
            this.appliance = appliance;
        }

        @Override
        public void turnOn() {
            appliance.turnOn();
        }

        @Override
        public void turnOff() {
            appliance.turnOff();
        }

        @Override
        public void use() {
            appliance.use();
            if (!(appliance.getState() instanceof ApplianceBrokenState)) {
                this.totalEnergyConsumed += appliance.getPowerConsumption();
            }
            if (appliance.getUsageLifetime() <= 0) {
                System.out.println("PROXY: " + appliance.getName() + " has exceeded its lifetime and broke.");
                appliance.setState(new ApplianceBrokenState());
            }
        }

        @Override
        public boolean isAvailable() {
            return false;
        }

        @Override
        public boolean isInUse() {
            return false;
        }

        @Override
        public void repair() {
            appliance.repair();
        }

        @Override
        public String getName() {
            return appliance.getName();
        }

        @Override
        public Room getRoom() {
            return null;
        }

        @Override
        public int getUsageLifetime() {
            return appliance.getUsageLifetime();
        }

        @Override
        public void updatePowerAndLifetimeUsage() {

        }

        public double getConsumptionCost(ElectricityPricingStrategy strategy) {
            if (strategy != null) {
                return totalEnergyConsumed * strategy.calculateElectricityPrice();
            }
            return 0;
        }
    }