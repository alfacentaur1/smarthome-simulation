package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.HeatingSystem;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Ventilation;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;

import java.util.Optional;
import java.util.Random;

/**
 * Concrete implementation of a sensor that detects inside temperature.
 * Generates events to control the {@link HeatingSystem} or {@link Ventilation} based on temperature deviations.
 */
public class TemperatureInsideSensor extends Sensor {
    /**
     * Constructs a new TemperatureInsideSensor.
     *
     * @param name The sensor's name.
     * @param model The sensor's model.
     * @param room The room location.
     */
    public TemperatureInsideSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    /**
     * Overrides the default notifyObservers to prevent notifications, as the logic
     * is moved to the {@code generateEvent} method in this specific implementation.
     *
     * @param event The event to broadcast (ignored here).
     */
    @Override
    public void notifyObservers(Event event) {

    }

    /**
     * Generates events based on random chance, simulating temperature fluctuations.
     * Events include {@code TEMPERATURE_LOW} (targets heating) and {@code TEMPERATURE_HIGH} (targets ventilation).
     */
    @Override
    public void generateEvent() {
        Random rand = new Random();
        double random = rand.nextDouble();
        if (random < 0.05) {
            // Temperature too low
            Optional<HouseholdItem> heatingOpt = findApplianceInCurrentRoom(HeatingSystem.class);
            notifyObservers(new Event("TEMP_LOW_COLD", this.getRoom(), 10, EventType.TEMPERATURE_LOW, heatingOpt));
        }
        else if (random < 0.1) {
            // Temperature too high
            Optional<HouseholdItem> ventOpt = findApplianceInCurrentRoom(Ventilation.class);
            notifyObservers(new Event("TEMP_HIGH_HOT", this.getRoom(), 10, EventType.TEMPERATURE_HIGH, ventOpt));
        }
    }
}