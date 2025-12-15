package cz.cvut.fel.omo.smarthome.model.concreteEquipment;

import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;

/**
 * Concrete implementation of {@link SportsEquipment} representing a yoga/joga mat.
 */
public class JogaMat extends SportsEquipment {
    /**
     * Constructs a new JogaMat instance.
     *
     * @param name The name of the equipment.
     * @param manufacturer The manufacturer.
     * @param model The model identifier.
     * @param room The room location.
     */
    public JogaMat(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }


}