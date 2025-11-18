package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.SportsEquipment;

public class SportsEquipmentNotInUseState implements SportsEquipmentState {
    @Override
    public SportsEquipmentState use(SportsEquipment equipment) {
        System.out.println(equipment.getName() + "sports equipment is not in use.");
        return new SportsEquipmentOperationalState();
    }


}
