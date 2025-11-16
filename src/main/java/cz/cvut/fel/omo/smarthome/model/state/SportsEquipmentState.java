package cz.cvut.fel.omo.smarthome.model.state;


import cz.cvut.fel.omo.smarthome.model.SportsEquipment;

public interface SportsEquipmentState {

    SportsEquipmentState use(SportsEquipment equipment);

    SportsEquipmentState repair(SportsEquipment equipment);
}
