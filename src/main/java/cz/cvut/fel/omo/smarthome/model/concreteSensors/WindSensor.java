package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Blinds;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.Room;

import java.util.Optional;
import java.util.Random;

/**
 * Concrete implementation of a sensor that detects external wind speed.
 * Generates events when high wind is detected, primarily targeting smart {@link Blinds}.
 */
public class WindSensor extends Sensor {
    /**
     * Constructs a new WindSensor.
     *
     * @param name The sensor's name.
     * @param model The sensor's model.
     * @param room The room location.
     */
    public WindSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    /**
     * Generates a {@code HIGH_WIND_DETECTED} event based on random chance.
     * The event targets {@link Blinds} in the current room, prompting them to close for protection.
     */
    @Override
    public void generateEvent() {
        Random rand = new Random();
        if (rand.nextDouble() < 0.05) {
            Optional<HouseholdItem> blindsOpt = findApplianceInCurrentRoom(Blinds.class);
            notifyObservers(new Event("WIND_HIGH_DETECTED", this.getRoom(), 10, EventType.HIGH_WIND_DETECTED, blindsOpt));
        }
    }
}