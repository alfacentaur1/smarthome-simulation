package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.state.ApplianceAlwaysOnState;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.extern.java.Log;

/**
 * Represents a concrete Fridge (Refrigerator) appliance in the smart home.
 * <p>
 * This appliance uses {@link ApplianceAlwaysOnState} to ensure it stays active
 * and consumes power continuously without transitioning to an OFF state.
 */
@Log
public class Fridge extends Appliance {

    /** The base power consumption of the refrigerator motor/cooling cycle. */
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
        // Fridges run 24/7, so we set the state to AlwaysOn immediately
        this.setState(new ApplianceAlwaysOnState());
    }

    /**
     * Processes events relevant to the Fridge.
     * <p>
     * For a Fridge, events are typically just acknowledged or logged as it
     * maintains its operation regardless of external triggers.
     *
     * @param event The event to process.
     */
    @Override
    protected void processEvent(Event event) {
        log.info(getName() + " acknowledging event: " + event.getEventType());
        // Since it's always on, it just marks the interaction as complete
        completeCurrentAction();
    }

    /**
     * Updates consumption but ignores Power Saving Mode threshold.
     * Refrigerator must maintain a constant temperature 24/7.
     */
    @Override
    public void updatePowerUsageAndLifetime() {
        double currentConsumption = getPowerConsumption();

        // Add the constant consumption based on the 0.40 kWh setting
        setTotalEnergyConsumed(getTotalEnergyConsumed() + currentConsumption);

        // Decrease usage lifetime if wear and tear is simulated
        decreaseUsageLifetime();
    }
}