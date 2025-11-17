package cz.cvut.fel.omo.smarthome.model.state;

    import cz.cvut.fel.omo.smarthome.model.Appliance;

    public class ApplianceOnState implements ApplianceState {
        @Override
        public ApplianceState turnOn(Appliance appliance) {
            System.out.println(appliance.getName() + " is already on.");
            return this;
        }

        @Override
        public ApplianceState turnOff(Appliance appliance) {
            System.out.println(appliance.getName() + " is turning off.");
            return new ApplianceOffState();
        }

        @Override
        public ApplianceState use(Appliance appliance) {
            if (!appliance.isInUse()) {
                System.out.println("Using " + appliance.getName());
                appliance.updatePowerAndLifetimeUsage();
                if (appliance.getUsageLifetime() <= 0 ) {
                    System.out.println(appliance.getName() + " broken!");
                    return new ApplianceBrokenState();
                }
                return this;
            }
            System.out.println(appliance.getName() + " is already being used.");
            return this;
        }

        @Override
        public ApplianceState repair(Appliance appliance) {
            System.out.println(appliance.getName() + " cannot be repaired while it is on.");
            return this;
        }
    }