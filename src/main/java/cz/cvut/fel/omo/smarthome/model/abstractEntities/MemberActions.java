package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

import java.util.Optional;

/**
 * Defines the core actions that a household member must be able to perform
 * related to event processing and simulation updates.
 * <p>
 * This interface outlines the API for member behavior within the simulation environment.
 */
public interface MemberActions {

    /**
     * Executes the necessary logic for the member during each simulation tick.
     * This usually involves checking the to-do list and processing pending tasks.
     */
    public void updateSimulationTick();

    /**
     * Attempts to generate a spontaneous new event based on the member's current state
     * or random chance (e.g., deciding to use an appliance or do sport).
     *
     * @return An {@code Optional} containing the generated event, or empty if no event is generated this tick.
     */
    public Optional<Event> generateEvent();

}