package cz.cvut.fel.omo.smarthome.model.factory;

import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;

/**
 * Concrete factory implementing {@link HouseholdItemsFactory}.
 * Responsible for creating specific {@link SportsEquipment} objects based on a type string (Factory Method pattern).
 */
public class SportsEquipmentFactory extends HouseholdItemsFactory{
    /**
     * Creates a concrete sports equipment instance based on the provided type string.
     *
     * @param itemType The string identifier for the equipment type (e.g., "treadmill", "yogamat").
     * @param name The name of the equipment.
     * @param manufacturer The manufacturer.
     * @param model The model identifier.
     * @param room The room location.
     * @return A new {@link SportsEquipment} instance.
     * @throws IllegalArgumentException if the equipment type is unknown.
     */
    @Override
    public SportsEquipment createItem(String itemType, String name, String manufacturer, String model, Room room) {

        return switch (itemType.toLowerCase()) {
            case "treadmill" -> new Treadmill(name, manufacturer, model, room);
            case "hangboard" -> new HangBoard(name, manufacturer, model, room);
            case "yogamat" -> new YogaMat(name, manufacturer, model, room);
            case "pullupbar" -> new PullUpBar(name, manufacturer, model, room);
            case "dumbbells" -> new Dumbbells(name, manufacturer, model, room);
            default -> throw new IllegalArgumentException("Unknown sports equipment type: " + itemType);
        };
    }

}