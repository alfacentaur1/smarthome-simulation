package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

import java.util.Objects;

/**
 * Represents a concrete Coffee Machine appliance in the smart home.
 * This appliance is primarily triggered by scheduled events like wake-up time,
 * providing the necessary morning caffeine boost.
 */
@Log
public class CoffeeMachine extends Appliance {

    /** The base power consumption when the coffee machine is running or in standby. */
    private static final double COFFEE_MACHINE_POWER_CONSUMPTION = 1;

    /**
     * Constructs a new CoffeeMachine appliance.
     *
     * @param name The name of the coffee machine (e.g., "Espresso Maker 3000").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the machine is located (typically the Kitchen).
     */
    public CoffeeMachine(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, COFFEE_MACHINE_POWER_CONSUMPTION);
    }

    /**
     * Processes events relevant to making coffee.
     * <p>
     * It specifically handles the {@code TIME_TO_WAKE_UP} event, automatically
     * starting the brewing process to prepare coffee for the waking members.
     * The action is performed instantly using the proxy, representing a quick start command.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        // Ignore other events
        if (Objects.requireNonNull(event.getEventType()) == EventType.TIME_TO_WAKE_UP) {
            log.info(getName() + " detected wake-up time. Starting to brew coffee instantly!");
            actionSuccess = this.performInstantAction();
        }

        // Handle success/failure logging and queuing
        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            // If the instant action failed (e.g., busy this tick), try again later
            this.todoList.add(event);
        }

        // Action completed, frees up the appliance for the next tick
        completeCurrentAction();
    }
}