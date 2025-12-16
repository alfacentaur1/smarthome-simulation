package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents a concrete Alarm System appliance in the smart home.
 * This device is designed to handle critical alert events (like burglar or fire alarms)
 * and typically performs actions instantly.
 */
@Log
public class AlarmSystem extends Appliance {

    /** The base power consumption of the alarm system (e.g., in standby mode). */
    // Modify if needed, fridge has 0.40 - note for consumption report
    private static final double ALARM_POWER_CONSUMPTION = 0.30;

    /**
     * Constructs a new AlarmSystem.
     *
     * @param name The name of the alarm system (e.g., "Main Security Panel").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the system is located.
     */
    public AlarmSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, ALARM_POWER_CONSUMPTION);
        // Alarm systems typically run 24/7, so we can ensure they start in the ON state
        this.turnOn();
    }

    /**
     * Processes events specific to the alarm system, primarily critical alerts.
     * <p>
     * For alarm events (BURGLAR_ALARM, FIRE_ALARM), it attempts to perform an instant action
     * (e.g., ringing a bell, notifying emergency services).
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case BURGLAR_ALARM, FIRE_ALARM:
                // Alarm systems must react immediately, so we use the instant action proxy
                log.info(getName() + " is handling critical event: " + event.getEventType());
                actionSuccess = this.performInstantAction();
                break;
            default:
                // Ignore other events for this type of appliance
                log.info(getName() + " ignoring event: " + event.getEventType());
                break;
        }

        // If the action was successful, the event is handled; otherwise, it's put back in the queue
        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            // Note: If performInstantAction fails (e.g., busy this tick), we try again later.
            this.todoList.add(event);
        }

        // Action completed, frees up the appliance for the next tick
        completeCurrentAction();
    }
}