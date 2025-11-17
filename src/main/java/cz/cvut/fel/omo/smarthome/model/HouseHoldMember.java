package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.state.ApplianceOffState;
import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentOperationalState;
import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

import static java.util.Optional.empty;

@Getter
@Setter
public abstract class HouseHoldMember implements MemberActions, Observer, Element {



    private String name;
    private int age;
    protected boolean isInAction = false;
    protected Queue<Event> todoList;
    protected final List<Event> handledEvents;
    protected List<HouseholdItem> allowedItems;

    protected Room currentRoom;
    //we need to manually call this reference when creating members AFTER creating the house :)
    protected House house;

    protected HouseHoldMember(String name, int age, Room startRoom) {
        this.name = name;
        this.age = age;
        this.currentRoom = startRoom;
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();
        this.allowedItems = new ArrayList<>();
        startRoom.addMember(this);
    }


    @Override
    public void update(Event event) {
        System.out.println(this.name + ": Received event: " + event.getEventType());
        if (this.isInAction) {
            System.out.println("    " + this.name + ": Busy. Adding to to-do list.");
            this.todoList.add(event);
        } else {
            System.out.println("    " + this.name + ": Free. Processing event now.");
            this.isInAction = true;
            processEvent(event);
        }
    }


    public void updateSimulationTick() {
        if (!isInAction && !todoList.isEmpty()) {
            Event eventToProcess = todoList.poll();
            System.out.println(this.name + ": Processing old task from queue: " + eventToProcess.getEventType());
            this.isInAction = true;
            processEvent(eventToProcess);
        }
    }

    public void completeCurrentAction() {
        System.out.println(this.name + ": Completed current action.");
        this.isInAction = false;
    }

    protected abstract void processEvent(Event event);



    public void moveToRoom(Room toRoom) {
        if (this.currentRoom != null) {
            System.out.println(this.name + " is moving from " + this.currentRoom.getName() + " to " + toRoom.getName());
            this.currentRoom.removeMember(this);
        }
        toRoom.addMember(this);
        this.currentRoom = toRoom;
    };

    //method called by builder
    public void addPermission(HouseholdItem item) {
        if (item != null) {
            this.allowedItems.add(item);
        }}


    //check if member is allowed to use the item (mainly used for sports equipment)
    protected boolean isAllowedToUse(HouseholdItem item) {
        return this.allowedItems.contains(item);
    }



    @Override
    public abstract void accept(ReportVisitor visitor);

    @Override
    public abstract void generateEvent();

    private Optional<SportsEquipment> getFreeSportsEquipment(List<HouseholdItem> sportsEquipments) {
        for (HouseholdItem item : sportsEquipments) {
            if (item instanceof SportsEquipment equipment) {
                if (!equipment.isInUse() && isAllowedToUse(equipment) && equipment.getState() instanceof SportsEquipmentOperationalState) {
                    return Optional.of(equipment);
                }
            }
        }
        return empty(); // no free equipment found
    }

    private Optional<Appliance> getFreeAppliance(List<HouseholdItem> appliances) {
        for (HouseholdItem item : appliances) {
            if (item instanceof Appliance appliance) {
                if (!appliance.isInUse() && isAllowedToUse(appliance) && appliance.getState() instanceof ApplianceOffState) {
                    return Optional.of(appliance);
                }
            }
        }
        return empty(); // no free appliance found
    }
}