package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents a concrete Lighting System appliance (e.g., smart lights or lighting controller)
 * in the smart home.
 * <p>
 * This appliance manages ambient lighting based on scheduled times or system-wide modes.
 *
 */
@Log
public class LightningSystem extends Appliance {

    /** The base power consumption of the lighting system when active. */
    private static final double LIGHTING_SYSTEM_POWER_CONSUMPTION = 1;

    /**
     * Constructs a new LightingSystem appliance.
     *
     * @param name The name of the lighting unit (e.g., "Living Room Lights").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the lighting system is installed.
     */
    public LightningSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room,  LIGHTING_SYSTEM_POWER_CONSUMPTION);
    }

    /**
     * Processes events relevant to activating or deactivating the lighting system.
     * <p>
     * It handles:
     * <ul>
     * <li>{@code TIME_TO_WAKE_UP}: Might turn on lights subtly (e.g., wake-up scenario).</li>
     * <li>{@code EVENING_MODE}: Turns on general ambient lighting for the evening.</li>
     * </ul>
     * The action is performed instantly using the proxy.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case TIME_TO_WAKE_UP:
                log.info(getName() + " detected wake-up time. Turning ON subtly.");
                actionSuccess = this.performInstantAction();
                break;
            case EVENING_MODE:
                log.info(getName() + " detected evening mode. Turning ON ambient lighting.");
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