package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

import java.util.Objects;

/**
 * Represents a concrete Pet Feeder appliance in the smart home.
 * <p>
 * This device automatically dispenses food based on detected needs or a schedule,
 * ensuring pets are fed on time.
 */
@Log
public class PetFeeder extends Appliance {

    /** The base power consumption of the pet feeder (for its motor and sensors). */
    private static final double PET_FEEDER_POWER_CONSUMPTION = 1;

    /**
     * Constructs a new PetFeeder appliance.
     *
     * @param name The name of the feeder unit (e.g., "Dog Food Dispenser").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the feeder is located.
     */
    public PetFeeder(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, PET_FEEDER_POWER_CONSUMPTION);
    }

    /**
     * Processes events relevant to dispensing food.
     * <p>
     * It specifically handles the {@code PET_NEEDS_FOOD} event, triggering the
     * mechanism to dispense a portion of food instantly.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        // Ignore other events
        if (Objects.requireNonNull(event.getEventType()) == EventType.PET_NEEDS_FOOD) {
            log.info(getName() + " detected pet needs food. Dispensing portion instantly.");
            actionSuccess = this.performInstantAction();
        }

        // Handle success/failure logging and queuing
        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            // If the instant action failed, the event is queued to be retried later
            this.todoList.add(event);
        }

        // Action completed, frees up the appliance for the next tick
        completeCurrentAction();
    }

}