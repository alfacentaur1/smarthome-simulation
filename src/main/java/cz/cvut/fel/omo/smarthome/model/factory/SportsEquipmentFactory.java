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
            case "treadmill" -> new Treadmill(name, manufacturer, model, room);
            case "hangboard" -> new HangBoard(name, manufacturer, model, room);
            case "jogamat" -> new JogaMat(name, manufacturer, model, room);
            case "pullupbar" -> new PullUpBar(name, manufacturer, model, room);
            case "dumbbells" -> new Dumbbells(name, manufacturer, model, room);
            default -> throw new IllegalArgumentException("Unknown sports equipment type: " + itemType);
        };
    }

}
