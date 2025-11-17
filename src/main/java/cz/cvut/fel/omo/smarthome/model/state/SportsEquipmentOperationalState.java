package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.SportsEquipment;

public class SportsEquipmentOperationalState implements SportsEquipmentState {
    @Override
    public SportsEquipmentState use(SportsEquipment equipment) {
        if (!equipment.isInUse()) {
            System.out.println("Using " + equipment.getName());
            return this;
        }
        System.out.println(equipment.getName() + " is already being used.");
        return this;
    }

}
