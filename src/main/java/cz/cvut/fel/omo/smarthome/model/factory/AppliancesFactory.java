package cz.cvut.fel.omo.smarthome.model.factory;


import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.*;

/**
 * Concrete factory implementing {@link HouseholdItemsFactory}.
 * Responsible for creating specific {@link Appliance} objects based on a type string (Factory Method pattern).
 */
public class AppliancesFactory extends HouseholdItemsFactory {
    /**
     * Creates a concrete appliance instance based on the provided type string.
     *
     * @param itemType The string identifier for the appliance type (e.g., "heating", "fridge").
     * @param name The name of the appliance.
     * @param manufacturer The manufacturer.
     * @param model The model identifier.
     * @param room The room location.
     * @return A new {@link HouseholdItem} which is an {@link Appliance}.
     * @throws IllegalArgumentException if the appliance type is unknown.
     */
    @Override
    public HouseholdItem createItem(String itemType, String name, String manufacturer, String model, Room room) {

        return switch (itemType.toLowerCase()) {
            case "heating" -> new HeatingSystem(name, manufacturer, model, room);
            case "fridge" -> new Fridge(name, manufacturer, model, room);
            case "coffeemachine" -> new CoffeeMachine(name, manufacturer, model, room);
            case "blinds" -> new Blinds(name, manufacturer, model, room);
            case "alarmsystem" -> new AlarmSystem(name, manufacturer, model, room);
            case "door" -> new Door(name, manufacturer, model, room);
            case "lightningsystem" -> new LightningSystem(name, manufacturer, model, room);
            case "petfeeder" -> new PetFeeder(name, manufacturer, model, room);
            case "ventilation" -> new Ventilation(name, manufacturer, model, room);
            case "wateringsystem" -> new WateringSystem(name, manufacturer, model, room);
            default -> throw new IllegalArgumentException("Unknown appliance type: " + itemType);
        };
    }
}