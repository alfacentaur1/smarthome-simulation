package cz.cvut.fel.omo.smarthome.model.factory;

import cz.cvut.fel.omo.smarthome.model.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.SportsEquipment;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.*;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;

public class SportsEquipmentFactory extends HouseholdItemsFactory{
    @Override
    public SportsEquipment createItem(String itemType, String name, String manufacturer, String model, Room room) {

        return switch (itemType.toLowerCase()) {
            case "bicycle" -> new Bicycle(name, manufacturer, model, room);
            case "hangboard" -> new HangBoard(name, manufacturer, model, room);
            case "inlineskates" -> new InlineSkates(name, manufacturer, model, room);
            case "pullupbar" -> new PullUpBar(name, manufacturer, model, room);
            case "tennisracket" -> new TennisRacket(name, manufacturer, model, room);
            default -> throw new IllegalArgumentException("Unknown sports equipment type: " + itemType);
        };
    }

}
