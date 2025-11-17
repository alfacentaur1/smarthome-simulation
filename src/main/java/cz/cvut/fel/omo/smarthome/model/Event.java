package cz.cvut.fel.omo.smarthome.model;

import javax.swing.text.html.Option;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Event implements Comparable<Event> {
    private String name;
    private boolean handled;
    private Room room;
    private int priority;
    private EventType eventType;
    private Optional<HouseholdItem> itemToUse;

    public Event(String name, Room room, int priority, EventType eventType, Optional<HouseholdItem> itemToUse) {
        this.itemToUse = itemToUse;
        this.name = name;
        this.handled = false;
        this.room = room;
        this.priority = priority;
        this.eventType = eventType;
    }

    public EventType getEventType() {
        return eventType;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(Event other) {
        return Integer.compare(this.priority, other.priority);
    }

    public Optional<HouseholdItem> getItemToUse() {
        return itemToUse;
    }

    public Room getRoom() {
        return room;
    }
}
