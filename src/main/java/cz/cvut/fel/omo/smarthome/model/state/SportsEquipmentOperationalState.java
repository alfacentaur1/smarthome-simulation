package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.SportsEquipment;

public class SportsEquipmentOperationalState implements SportsEquipmentState {
    @Override
    public SportsEquipmentState use(SportsEquipment equipment) {
        if (!equipment.isInUse()) {
            System.out.println("Using " + equipment.getName());
            equipment.decreaseUsageLifetime();
            if (equipment.getUsageLifetime() <= 0 ) {
                System.out.println(equipment.getName() + " broken!");
                return new SportsEquipmentBrokenState();
            }
            return this;
        }
        System.out.println(equipment.getName() + " is already being used.");
        return this;
    }

    @Override
    public SportsEquipmentState repair(SportsEquipment equipment) {
        System.out.println(equipment.getName() + " cannot be repaired while not broken.");
        return this;
    }
}
