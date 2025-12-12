package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Blinds;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.LightningSystem;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;

import java.util.Optional;
import java.util.Random;

/**
 * Concrete implementation of a sensor that detects ambient light levels.
 * Generates events related to dawn (wake-up) or dusk (evening mode), targeting blinds and lighting systems.
 */
public class LightSensor extends Sensor {
    /**
     * Constructs a new LightSensor.
     *
     * @param name The sensor's name.
     * @param model The sensor's model.
     * @param room The room location.
     */
    public LightSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    /**
     * Generates an event based on random chance, simulating changes in ambient light.
     * Events include {@code TIME_TO_WAKE_UP} (simulating dawn) and {@code EVENING_MODE} (simulating dusk).
     */
    @Override
    public void generateEvent() {
        Random rand = new Random();
        double random = rand.nextDouble();

        if (random < 0.05) {
            // Morning light detected
            Optional<HouseholdItem> blindsOpt = findApplianceInCurrentRoom(Blinds.class);
            if (blindsOpt.isEmpty()) {
                blindsOpt = findApplianceInCurrentRoom(LightningSystem.class);
            }
            notifyObservers(new Event("LIGHT_BRIGHT_MORNING", this.getRoom(), 10, EventType.TIME_TO_WAKE_UP, blindsOpt));
        }
        else if (random < 0.1) {
            // Evening light detected
            Optional<HouseholdItem> lightsOpt = findApplianceInCurrentRoom(LightningSystem.class);
            if (lightsOpt.isPresent()) {
                notifyObservers(new Event("LIGHT_DARK_EVENING", this.getRoom(), 10, EventType.EVENING_MODE, lightsOpt));
            }
        }
    }
}