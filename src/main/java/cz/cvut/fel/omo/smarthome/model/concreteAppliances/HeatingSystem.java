package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents a concrete Heating System appliance (e.g., boiler, heat pump, or smart thermostat controller)
 * in the smart home.
 * <p>
 * This appliance actively manages the room temperature by switching its state (ON/OFF)
 * based on thermal events detected by sensors.
 */
@Log
public class HeatingSystem extends Appliance {

    /** The base power consumption of the heating system when active (e.g., running the pump or fan). */
    private static final double HEATING_SYSTEM_POWER_CONSUMPTION = 1;

    /**
     * Constructs a new HeatingSystem appliance.
     *
     * @param name The name of the heating unit (e.g., "Main Boiler Controller").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the primary unit/controller is located.
     */
    public HeatingSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room,  HEATING_SYSTEM_POWER_CONSUMPTION);
    }

    /**
     * Processes events relevant to temperature regulation.
     * <p>
     * It handles:
     * <ul>
     * <li>{@code TEMPERATURE_LOW}: Turns the heating system ON to raise the temperature.</li>
     * <li>{@code TEMPERATURE_HIGH}: Turns the heating system OFF to save energy and let the temperature drop.</li>
     * </ul>
     * Uses helper methods to change the appliance state.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case TEMPERATURE_LOW:
                log.info(getName() + " detected low temperature. Turning ON.");
                actionSuccess = this.turnOnState();
                break;
            case TEMPERATURE_HIGH:
                log.info(getName() + " detected high temperature. Turning OFF.");
                actionSuccess = this.turnOffState();
                break;
            default:
                // Ignore other events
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