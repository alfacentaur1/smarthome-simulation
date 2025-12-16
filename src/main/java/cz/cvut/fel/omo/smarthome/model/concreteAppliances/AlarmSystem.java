package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.state.ApplianceAlwaysOnState;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents a concrete Alarm System appliance in the smart home.
 * This device handles critical alerts and operates continuously using {@link ApplianceAlwaysOnState}.
 */
@Log
public class AlarmSystem extends Appliance {

    /** The base power consumption of the alarm system (0.30 kWh). */
    private static final double ALARM_POWER_CONSUMPTION = 0.30;

    /**
     * Constructs a new AlarmSystem and sets its state to Always On.
     *
     * @param name The name of the alarm system.
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the system is located.
     */
    public AlarmSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, ALARM_POWER_CONSUMPTION);
        // Ensure the alarm starts and stays in the Always On state
        this.setState(new ApplianceAlwaysOnState());
    }

    /**
     * Processes critical security events.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case BURGLAR_ALARM, FIRE_ALARM:
                log.info(getName() + " is handling critical event: " + event.getEventType());
                actionSuccess = this.performInstantAction();
                break;
            default:
                log.info(getName() + " ignoring event: " + event.getEventType());
                actionSuccess = true; // Non-critical events are simply acknowledged
                break;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    /**
     * Updates consumption but ignores Power Saving Mode threshold.
     * Security systems must always run at full reliability.
     */
    @Override
    public void updatePowerUsageAndLifetime() {
        double currentConsumption = getPowerConsumption();

        // Linear consumption: 0.30 kWh per tick
        setTotalEnergyConsumed(getTotalEnergyConsumed() + currentConsumption);

        // Wear and tear
        decreaseUsageLifetime();
    }
}