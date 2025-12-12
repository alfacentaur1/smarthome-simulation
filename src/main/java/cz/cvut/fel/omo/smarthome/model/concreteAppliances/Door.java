package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents a Motorized Door or a Smart Lock appliance in the smart home.
 * This appliance reacts to scheduled or system-wide mode events (e.g., unlocking in the morning,
 * locking up at night).
 */
@Log
public class Door extends Appliance {

    /** The base power consumption of the motorized door mechanism (typically low, used during operation). */
    private static final double DOOR_POWER_CONSUMPTION = 1;

    /**
     * Constructs a new Door appliance.
     *
     * @param name The name of the door unit (e.g., "Main Entrance Lock" or "Garage Door Opener").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the door is located (e.g., Garage, Entrance Hall).
     */
    public Door(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, DOOR_POWER_CONSUMPTION);
    }

    /**
     * Processes events relevant to controlling the door's state (open/close, lock/unlock).
     * <p>
     * It handles:
     * <ul>
     * <li>{@code TIME_TO_WAKE_UP}: Might unlock the main door or open the garage door.</li>
     * <li>{@code EVENING_MODE}: Might lock all exterior doors for the night.</li>
     * </ul>
     * <p>
     * The action is performed instantly using the proxy, representing a quick lock/unlock command.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case TIME_TO_WAKE_UP:
                log.info(getName() + " detected wake-up time. Unlocking/Opening instantly.");
                actionSuccess = this.performInstantAction();
                break;
            case EVENING_MODE:
                log.info(getName() + " detected evening mode. Locking/Closing instantly.");
                actionSuccess = this.performInstantAction();
                break;
            default:
                // Ignore other events
                break;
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