package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;

import java.util.List;

public class Mom extends HouseHoldMemberActions {

    private List<String> shoppingList;


    protected Mom(List<Appliance> allowedAppliances, List<Event> handledEvents, List<Event> canHandleEvents, List<Event> canGenerateEvents) {
        super(allowedAppliances, handledEvents, canHandleEvents, canGenerateEvents);
    }

    @Override
    public void generateEvent() {

    }

    @Override
    public void useSportsEquipment(SportsEquipment sportsEquipment) {

    }

    @Override
    public void useAppliance(Appliance appliance) {

    }

    @Override
    public void repairAppliance(Appliance appliance) {

    }

    @Override
    public void moveToRoom(Room room) {

    }

    public void orderGroceries() {
        // Implementation of ordering groceries
    }

    public void addItemsToShoppingList(List<String> items) {
        // Implementation of adding items to shopping list
    }

    public void callFirefighters() {
        // Implementation of calling firefighters
    }

    public void startCooking() {
        // Implementation of starting cooking
    }



}
