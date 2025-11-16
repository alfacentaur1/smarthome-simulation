package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.SportsEquipment;

public class SportsEquipmentBrokenState implements SportsEquipmentState {
    @Override
    public SportsEquipmentState use(SportsEquipment equipment) {
        System.out.println(equipment.getName() + " is broken and cannot be used.");
        return this;
    }

    @Override
    public SportsEquipmentState repair(SportsEquipment equipment) {
        System.out.println("Repairing " + equipment.getName());
        equipment.resetUsageLifetime();
        System.out.println(equipment.getName() + " has been repaired.");
        return new SportsEquipmentOperationalState();
    }
}
