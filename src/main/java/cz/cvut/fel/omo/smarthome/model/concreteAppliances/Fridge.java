package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents a concrete Fridge (Refrigerator) appliance in the smart home.
 * <p>
 * Unlike many other appliances, the Fridge is assumed to be constantly running
 * to maintain temperature and its primary interaction is continuous power consumption
 * rather than reaction to specific external events.
 */
@Log
public class Fridge extends Appliance {

    /** The base power consumption of the refrigerator motor/cooling cycle. */
    // Modify if needed, alarm has 0.30 - note for consumption report
    private static final double FRIDGE_POWER_CONSUMPTION = 0.40;

    /**
     * Constructs a new Fridge appliance.
     *
     * @param name The name of the fridge unit (e.g., "Kitchen Freezer").
     * @param manufacturer The manufacturer.
     * @param model The model.
     * @param room The room where the fridge is located (typically the Kitchen).
     */
    public Fridge(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, FRIDGE_POWER_CONSUMPTION);
        // Fridges typically run 24/7, so we can ensure they start in the ON state
        this.turnOn();
    }

    /**
     * Processes events relevant to the Fridge.
     * <p>
     * In this basic implementation, the Fridge does not react to external events
     * (like wake-up time or alarms) and simply completes the current action immediately.
     * Its primary function (cooling and power consumption) is handled by the {@code updateSimulationTick()}
     * method in the abstract {@code Appliance} class, which is called continuously.
     *
     * @param event The event to process (currently ignored).
     */
    @Override
    protected void processEvent(Event event) {
        // Since the Fridge primarily runs continuously and doesn't react to most events,
        // we just mark the current action as complete (in case an external system sends it an event).
        completeCurrentAction();
    }


}