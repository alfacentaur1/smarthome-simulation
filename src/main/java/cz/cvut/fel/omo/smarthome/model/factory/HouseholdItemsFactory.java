package cz.cvut.fel.omo.smarthome.model.factory;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public abstract class HouseholdItemsFactory{

    public abstract HouseholdItem createItem(String itemType, String name, String manufacturer, String model, Room room);
}
