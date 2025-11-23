package cz.cvut.fel.omo.smarthome.model.state;


import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;

public interface SportsEquipmentState {
    SportsEquipmentState use(SportsEquipment sportsEquipment);

    default boolean isAvailable() {
        return false;
    }

    default boolean isInUse() {
        return false;
    }
}
