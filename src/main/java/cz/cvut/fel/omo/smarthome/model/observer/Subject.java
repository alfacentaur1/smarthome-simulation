package cz.cvut.fel.omo.smarthome.model.observer;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

/**
 * Interface for the Subject (Observable) pattern.
 * Defines the contract for entities that can be observed and send notifications.
 */
public interface Subject {
    /**
     * Registers an observer to receive future event notifications.
     *
     * @param o The observer to attach.
     */
    void attach(Observer o);

    /**
     * Unregisters an observer, stopping event notifications to it.
     *
     * @param o The observer to detach.
     */
    void detach(Observer o);

    /**
     * Notifies all currently attached observers about a new event.
     *
     * @param event The event to broadcast.
     */
    void notifyObservers(Event event);
}