package cz.cvut.fel.omo.smarthome.model;

import lombok.Getter;
import lombok.Setter;

import javax.swing.text.html.Option;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
@Getter
@Setter
public class Event implements Comparable<Event> {
    private String name;
    private Room room;
    private int priority;
    private EventType eventType;
    private Optional<HouseholdItem> itemToUse;

    public Event(String name, Room room, int priority, EventType eventType, Optional<HouseholdItem> itemToUse) {
        this.itemToUse = itemToUse;
        this.name = name;
        this.room = room;
        this.priority = priority;
        this.eventType = eventType;
    }

    @Override
    public int compareTo(Event other) {
        return Integer.compare(this.priority, other.priority);
    }

}
