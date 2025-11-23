    package cz.cvut.fel.omo.smarthome.model.state;

    import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
    import lombok.extern.java.Log;

    @Log
    public class SportsEquipmentInUseState implements SportsEquipmentState {
        @Override
        public SportsEquipmentState use(SportsEquipment sportsEquipment) {
            log.info(sportsEquipment.getName() + " is no longer in use.");
            return new SportsEquipmentNotInUseState();
        }

        @Override
        public boolean isInUse() {
            return true;
        }
    }