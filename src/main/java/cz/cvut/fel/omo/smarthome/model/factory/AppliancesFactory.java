package cz.cvut.fel.omo.smarthome.model.factory;


import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.*;

public class AppliancesFactory extends HouseholdItemsFactory {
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
