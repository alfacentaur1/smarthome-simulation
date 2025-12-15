package cz.cvut.fel.omo.smarthome.model.concreteEquipment;

import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;

/**
 * Concrete implementation of {@link SportsEquipment} representing a yoga mat.
 */
public class YogaMat extends SportsEquipment {
    /**
     * Constructs a new YogaMat instance.
     *
     * @param name The name of the equipment.
     * @param manufacturer The manufacturer.
     * @param model The model identifier.
     * @param room The room location.
     */
    public YogaMat(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }


}