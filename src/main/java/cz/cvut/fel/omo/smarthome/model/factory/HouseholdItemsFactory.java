package cz.cvut.fel.omo.smarthome.model.factory;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;

/**
 * Abstract factory class defining the contract for creating different types of {@link HouseholdItem}s.
 * Implements the Abstract Factory/Factory Method pattern.
 */
public abstract class HouseholdItemsFactory{

    /**
     * Abstract method for creating a concrete {@link HouseholdItem} based on its type.
     *
     * @param itemType The string identifier for the item type.
     * @param name The name of the item.
     * @param manufacturer The manufacturer.
     * @param model The model identifier.
     * @param room The room location.
     * @return A new {@link HouseholdItem} instance.
     */
    public abstract HouseholdItem createItem(String itemType, String name, String manufacturer, String model, Room room);
}