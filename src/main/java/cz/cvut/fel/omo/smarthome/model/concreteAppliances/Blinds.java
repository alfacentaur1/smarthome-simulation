package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents Motorized/Smart Blinds or Shutters in the smart home.
 * This appliance reacts to environmental or scheduling events, such as harsh weather
 * or alarms, by adjusting its position (opening or closing).
 */
@Log
public class Blinds extends Appliance {

    /** The base power consumption of the motorized blinds (typically low). */
    private static final double BLINDS_POWER_CONSUMPTION = 1;

    /**
     * Constructs a new Blinds appliance.
     *
     * @param name The name of the blinds unit (e.g., "South Window Blinds").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the blinds are located.
     */
    public Blinds(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, BLINDS_POWER_CONSUMPTION);
    }

    /**
     * Processes events relevant to controlling the blinds' position.
     * <p>
     * It handles:
     * <ul>
     * <li>{@code HIGH_WIND_DETECTED}: The blinds might close automatically to protect the window/themselves.</li>
     * <li>{@code TIME_TO_WAKE_UP}: The blinds might open to let in sunlight.</li>
     * </ul>
     * <p>
     * The action is performed instantly using the proxy, as blinds usually react quickly.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case HIGH_WIND_DETECTED:
                log.info(getName() + " detected high wind. Closing instantly for protection.");
                actionSuccess = this.performInstantAction();
                break;
            case TIME_TO_WAKE_UP:
                log.info(getName() + " detected wake-up time. Opening instantly to let the sun in.");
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
            // If the instant action failed (e.g., the blinds were busy this tick), try again later
            this.todoList.add(event);
        }

        // Action completed, frees up the appliance for the next tick
        completeCurrentAction();
    }
}