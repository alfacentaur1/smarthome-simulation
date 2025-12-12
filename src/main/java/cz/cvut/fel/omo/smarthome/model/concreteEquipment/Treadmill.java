package cz.cvut.fel.omo.smarthome.model.concreteEquipment;

import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;

/**
 * Concrete implementation of {@link SportsEquipment} representing a treadmill.
 */
public class Treadmill extends SportsEquipment {
    /**
     * Constructs a new Treadmill instance.
     *
     * @param name The name of the equipment.
     * @param manufacturer The manufacturer.
     * @param model The model identifier.
     * @param room The room location.
     */
    public Treadmill(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }


}