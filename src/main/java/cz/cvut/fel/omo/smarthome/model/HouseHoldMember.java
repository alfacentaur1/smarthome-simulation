package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.PriorityQueue;

public abstract class HouseHoldMember implements MemberActions, Observer, Element {

    private String name;
    private int age;
    protected boolean isInAction = false;
    protected Queue<Event> todoList;
    protected final List<Event> handledEvents;

    protected Room currentRoom;

    protected HouseHoldMember(String name, int age, Room startRoom) {
        this.name = name;
        this.age = age;
        this.currentRoom = startRoom;
        this.handledEvents = new ArrayList<>();
        this.todoList = new PriorityQueue<>();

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

    public String getName() { return name; }
    public int getAge() { return age; }

    public Room getCurrentRoom() {
        return this.currentRoom;
    }

    public void moveToRoom(Room toRoom) {
        if (this.currentRoom != null) {
            System.out.println(this.name + " is moving from " + this.currentRoom.getName() + " to " + toRoom.getName());
            this.currentRoom.removeMember(this);
        }
        toRoom.addMember(this);
        this.currentRoom = toRoom;
    };

    public List<Event> getHandledEvents() {
        return handledEvents;
    }

    @Override
    public abstract void accept(ReportVisitor visitor);
}