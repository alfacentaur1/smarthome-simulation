package cz.cvut.fel.omo.smarthome.model.concreteMembers;
import cz.cvut.fel.omo.smarthome.model.House;
import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;

public class Mom extends HouseHoldMember {

    protected Mom(String name, int age, Room startRoom) {
        super(name, age, startRoom);
    }

    /**
     * Mom's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        Optional<HouseholdItem> itemOpt = event.getItemToUse();


        // 1. check if the event is in a different room, if so, move there
        if (itemOpt.isPresent() && itemOpt.get().getRoom() != this.currentRoom) {
            System.out.println("    MOM: Moving to " + itemOpt.get().getRoom().getName() + " to handle: " + event.getEventType());
            moveToRoom(itemOpt.get().getRoom());
        }
        switch (event.getEventType()) {
            case FRIDGE_EMPTY:
                actionSuccess = this.orderGroceries();
                break;

            case FRIDGE_LOW_STOCK:
                actionSuccess = this.addItemsToShoppingList();
                break;


            case TIME_TO_COOK:
                actionSuccess = this.startCooking();
                break;

            case FIRE_ALARM:
                actionSuccess = this.callFirefighters();
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            case BURGLAR_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            default:
                System.out.println("    MOM: Ignoring event: " + event.getEventType());
                return;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("    MOM: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Mom's Unique Actions ---

    private boolean orderGroceries() {
        System.out.println("    ...Mom is ordering groceries online...");
        return true;
    }

    private boolean addItemsToShoppingList() {
        System.out.println("    ...Mom added items to shopping list...");
        return true;
    }

    private boolean callFirefighters() {
        System.out.println("    ...Mom is calling 150...");
        return true;
    }

    private boolean startCooking() {
        System.out.println("    ...Mom is starting to cook dinner...");
        return true;
    }

    private boolean runToGarden(Room room){
        this.moveToRoom(room);
        System.out.println("    ...Mom is running to the garden...");
        return true;
    }

    // --- Other Inherited Methods ---

    @Override
    public void generateEvent() {
    }
}