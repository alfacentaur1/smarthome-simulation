package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Mom extends HouseHoldMember implements Observer {

    protected Queue<Event> todoList; // Holds tasks when Mom is busy

    protected Mom(String name, int age) {
        super(name, age);
        this.todoList = new LinkedList<>();
    }

    /**
     * Called by a Sensor (Subject) when an event occurs.
     */
    @Override
    public void update(Event event) {

        if (this.isInAction) {
            System.out.println("    MOM: Busy. Adding to to-do list.");
            this.todoList.add(event); // Add to queue if busy
        } else {
            System.out.println("    MOM: Free. Processing event now.");
            this.isInAction = true; // Set state to busy
            processEvent(event);    // Process immediately
        }
    }

    /**
     * The internal "brain" to decide which action to take.
     */
    private void processEvent(Event event) {

        switch (event.getEventType()) {

            case FRIDGE_EMPTY:
                System.out.println("    MOM: Fridge is empty. Ordering groceries.");
                this.orderGroceries();
                break;

            case FRIDGE_LOW_STOCK:
                System.out.println("    MOM: Fridge stock is low. Updating shopping list.");
                this.addItemsToShoppingList(List.of("Milk", "Eggs"));
                break;

            case FIRE_ALARM:
                System.out.println("    MOM: FIRE! Calling firefighters!");
                this.callFirefighters();
                break;

            case TIME_TO_COOK:
                System.out.println("    MOM: It's time to cook.");
                this.startCooking();
                break;

            default:
                System.out.println("    MOM: Ignoring event: " + event.getEventType());
                break;
        }
        handledEvents.add(event.getEventType());
        completeCurrentAction();

    }

    /**
     * Called by the main simulation loop (House) in each tick.
     * Processes one item from the queue if Mom is free.
     */
    public void updateSimulationTick() {
        if (!isInAction && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll(); // Get the oldest task
            System.out.println("MOM: Processing old task from queue: " + eventToProcess.getEventType());

            this.isInAction = true;
            processEvent(eventToProcess);
        }

    }

    // --- Public Actions (What Mom can do) ---

    public void orderGroceries() {

        System.out.println("    ...Mom is ordering groceries online...");
    }

    public void addItemsToShoppingList(List<String> items) {
        System.out.println("    ...Mom added items to shopping list...");
    }

    public void callFirefighters() {
        System.out.println("    ...Mom is calling 150...");
    }

    public void startCooking() {
        System.out.println("    ...Mom is starting to cook dinner...");
        // Note: This action should take time.
        // completeCurrentAction() would be called later.
    }

    // --- Other Inherited Methods ---

    @Override
    public void generateEvent() {
        // Mom can also generate events if needed
    }

    @Override
    public void useSportsEquipment(SportsEquipment sportsEquipment) {
        // Not Mom's role
    }

    @Override
    public void useAppliance(Appliance appliance) {
    }

    @Override
    public void repairAppliance(Appliance appliance) {
        // Not Mom's role
    }

    @Override
    public void moveToRoom(Room room) {
    }

    public void completeCurrentAction() {
        System.out.println("MOM: Completed current action.");
        this.isInAction = false;
    }


}