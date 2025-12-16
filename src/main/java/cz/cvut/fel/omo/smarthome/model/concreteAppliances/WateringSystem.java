package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

import java.util.Objects;

/**
 * Represents a concrete Smart Watering System appliance (e.g., automated sprinkler controller or drip irrigation)
 * in the smart home.
 * <p>
 * This appliance manages indoor or outdoor plant hydration by switching its state (ON/OFF)
 * based on soil moisture or humidity sensor readings.
 */
@Log
public class WateringSystem extends Appliance {

    /** The base power consumption of the watering system when active (running pumps/valves). */
    private static final double WATERING_SYSTEM_POWER_CONSUMPTION = 1;

    /**
     * Constructs a new WateringSystem appliance.
     *
     * @param name The name of the watering unit (e.g., "Garden Sprinkler Controller").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room or location where the controller is housed.
     */
    public WateringSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, WATERING_SYSTEM_POWER_CONSUMPTION);
    }

    /**
     * Processes events relevant to hydration needs.
     * <p>
     * It specifically handles the {@code LOW_HUMIDITY_DETECTED} event, which triggers
     * the system to turn ON and start watering.
     * Uses a helper method to change the appliance state (turning ON).
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        // Other events are ignored
        if (Objects.requireNonNull(event.getEventType()) == EventType.LOW_HUMIDITY_DETECTED) {
            log.info(getName() + " detected low humidity/dry soil. Turning ON watering.");
            actionSuccess = this.turnOnState();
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