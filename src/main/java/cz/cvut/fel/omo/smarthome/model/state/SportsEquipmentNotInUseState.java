package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.SportsEquipment;

public class SportsEquipmentNotInUseState implements SportsEquipmentState {
    @Override
    public SportsEquipmentState use(SportsEquipment sportsEquipment) {
        System.out.println(sportsEquipment.getName() + " is now in use.");
        return new SportsEquipmentInUseState();
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}