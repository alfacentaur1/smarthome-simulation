package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents a concrete Ventilation System appliance (e.g., smart fan, extractor, or air handler)
 * in the smart home.
 * <p>
 * This appliance actively manages air quality and humidity by switching its state (ON/OFF)
 * based on internal events like cooking, showering, or emergencies.
 */
@Log
public class Ventilation extends Appliance {

    /** The base power consumption of the ventilation system when active. */
    private static final double VENTILATION_POWER_CONSUMPTION = 1;

    /**
     * Constructs a new Ventilation appliance.
     *
     * @param name The name of the ventilation unit (e.g., "Kitchen Extractor Fan").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the ventilation system is installed.
     */
    public Ventilation(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, VENTILATION_POWER_CONSUMPTION);
    }

    /**
     * Processes events relevant to air quality and emergency response.
     * <p>
     * It handles:
     * <ul>
     * <li>{@code FIRE_ALARM}: Turns ON ventilation immediately (if safe to do so, depending on design) or may be linked to other systems.</li>
     * <li>{@code SHOWERING}: Turns ON to remove humidity (e.g., in a bathroom).</li>
     * <li>{@code TIME_TO_COOK}: Turns ON to remove smoke/odors (e.g., in a kitchen).</li>
     * </ul>
     * Uses helper methods to change the appliance state (turning ON ventilation).
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        switch (event.getEventType()) {
            case FIRE_ALARM:
                log.info(getName() + " detected fire alarm. Turning ON ventilation/extraction.");
                actionSuccess = this.turnOnState();
                break;
            case SHOWERING:
                log.info(getName() + " detected showering. Turning ON to remove humidity.");
                actionSuccess = this.turnOnState();
                break;
            case TIME_TO_COOK:
                log.info(getName() + " detected cooking time. Turning ON to remove odors.");
                actionSuccess = this.turnOnState();
                break;
            default:
                // Other events are ignored
                break;
        }

        // Handle success/failure logging and queuing
        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            // If state change failed, the event is queued to be retried later
            this.todoList.add(event);
        }

        // Action completed, frees up the appliance for the next tick
        completeCurrentAction();
    }

}