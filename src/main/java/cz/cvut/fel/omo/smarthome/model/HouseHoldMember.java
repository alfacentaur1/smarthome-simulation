package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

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

    //bag for finding free item to use, to generate events
    //in simulation class we will be calling this method, we need to build the house first
    protected House house;

    protected HouseHoldMember(String name, int age, Room startRoom) {
        this.name = name;
        this.age = age;
        this.currentRoom = startRoom;
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();
        this.allowedItems = new ArrayList<>();

        if (startRoom != null) {
            startRoom.addMember(this);
        }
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
}