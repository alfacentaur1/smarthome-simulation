package cz.cvut.fel.omo.smarthome.model.eventLogic;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.Getter;
import lombok.Setter;

import java.util.Optional;

/**
 * Represents an event occurring in the smart home, such as a sensor reading,
 * a scheduled action, or an emergency.
 * Implements {@link Comparable} for use in {@link java.util.PriorityQueue}.
 */
@Getter
@Setter
public class Event implements Comparable<Event> {
    private String name;
    private Room room;
    private int priority;
    private EventType eventType;
    private Optional<HouseholdItem> itemToUse;

    /**
     * Constructs a new Event.
     *
     * @param name A descriptive name for the event.
     * @param room The room where the event originated or targets.
     * @param priority The priority level (lower value means higher priority, following convention).
     * @param eventType The specific type of the event, defined by {@link EventType}.
     * @param itemToUse An optional reference to a specific item that should be used to handle the event.
     */
    public Event(String name, Room room, int priority, EventType eventType, Optional<HouseholdItem> itemToUse) {
        this.itemToUse = itemToUse;
        this.name = name;
        this.room = room;
        this.priority = priority;
        this.eventType = eventType;
    }

    /**
     * Compares this event with another event based on priority.
     * Higher integer value means higher priority (processed first).
     *
     * @param other The other event to compare against.
     * @return A negative integer, zero, or a positive integer as this event's priority is less than, equal to, or greater than the specified event's priority.
     */
    @Override
    public int compareTo(Event other) {
        return Integer.compare(other.priority, this.priority);
    }

}