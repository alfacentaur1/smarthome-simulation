package cz.cvut.fel.omo.smarthome.model;

public class Event {
    private String name;
    private boolean handled;
    private Room room;
    private int priority;
    private EventType eventType;

    public Event(String name, Room room, int priority, EventType eventType) {
        this.name = name;
        this.handled = false;
        this.room = room;
        this.priority = priority;
        this.eventType = eventType;
    }

    public EventType getEventType() {
        return eventType;
    }

}
