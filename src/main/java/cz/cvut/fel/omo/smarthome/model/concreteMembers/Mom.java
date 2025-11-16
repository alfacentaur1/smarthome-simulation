package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Mom extends HouseHoldMember {

    protected Mom(String name, int age) {
        super(name, age);
    }

    /**
     * Mom's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {
            case FRIDGE_EMPTY:
                this.orderGroceries();
                completeCurrentAction();
                break;

            case FRIDGE_LOW_STOCK:
                this.addItemsToShoppingList();
                completeCurrentAction();
                break;

            case FIRE_ALARM:
                this.callFirefighters();
                completeCurrentAction();
                break;

            case TIME_TO_COOK:
                this.startCooking();
                completeCurrentAction();
                break;

            default:
                System.out.println("    MOM: Ignoring event: " + event.getEventType());
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Mom's Unique Actions ---

    private void orderGroceries() {
        System.out.println("    ...Mom is ordering groceries online...");
    }

    private void addItemsToShoppingList() {
        System.out.println("    ...Mom added items to shopping list...");
    }

    private void callFirefighters() {
        System.out.println("    ...Mom is calling 150...");
    }

    private void startCooking() {
        System.out.println("    ...Mom is starting to cook dinner...");

    }

    // --- Other Inherited Methods (must be here because of MemberActions) ---

    @Override
    public void generateEvent() {
    }
}

