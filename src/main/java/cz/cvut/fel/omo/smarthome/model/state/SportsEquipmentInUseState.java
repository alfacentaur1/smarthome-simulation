// src/main/java/cz/cvut/fel/omo/smarthome/model/state/SportsEquipmentInUseState.java
    package cz.cvut.fel.omo.smarthome.model.state;

    import cz.cvut.fel.omo.smarthome.model.SportsEquipment;

    public class SportsEquipmentInUseState implements SportsEquipmentState {
        @Override
        public SportsEquipmentState use(SportsEquipment sportsEquipment) {
            System.out.println(sportsEquipment.getName() + " is no longer in use.");
            return new SportsEquipmentNotInUseState();
        }

        @Override
        public boolean isInUse() {
            return true;
        }
    }