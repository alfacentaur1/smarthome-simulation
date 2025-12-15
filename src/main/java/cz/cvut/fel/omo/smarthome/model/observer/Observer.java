package cz.cvut.fel.omo.smarthome.model.observer;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

/**
 * Interface for the Observer pattern.
 * Defines the contract for entities that are interested in receiving event notifications.
 */
public interface Observer {
    /**
     * Called by the subject to notify the observer of a new event.
     *
     * @param event The event that occurred.
     */
    void update(Event event);
}