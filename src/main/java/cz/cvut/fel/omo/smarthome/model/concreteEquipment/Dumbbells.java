package cz.cvut.fel.omo.smarthome.model.concreteEquipment;

import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;

/**
 * Concrete implementation of {@link SportsEquipment} representing a set of dumbbells.
 */
public class Dumbbells extends SportsEquipment {
    /**
     * Constructs a new Dumbbells instance.
     *
     * @param name The name of the equipment (e.g., "Adjustable Dumbbells").
     * @param manufacturer The manufacturer.
     * @param model The model identifier.
     * @param room The room location.
     */
    public Dumbbells(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }


}