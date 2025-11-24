package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import lombok.extern.java.Log;

@Log
public class SportsEquipmentNotInUseState implements SportsEquipmentState {
    @Override
    public SportsEquipmentState use(SportsEquipment sportsEquipment) {
        log.info(sportsEquipment.getName() + " is now in use.");
        return new SportsEquipmentInUseState();
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}