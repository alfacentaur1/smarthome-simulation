package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Ventilation;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.WateringSystem;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;

import java.util.Optional;
import java.util.Random;

/**
 * Concrete implementation of a sensor that detects humidity/moisture levels.
 * Generates events related to leaks, showering, or dry conditions, targeting relevant appliances.
 */
public class HumiditySensor extends Sensor {
    /**
     * Constructs a new HumiditySensor.
     *
     * @param name The sensor's name.
     * @param model The sensor's model.
     * @param room The room location.
     */
    public HumiditySensor(String name, String model, Room room) {
        super(name, model, room);
    }

    /**
     * Generates an event based on random chance.
     * Events include {@code PIPE_LEAK}, {@code SHOWERING} (high humidity), or {@code LOW_HUMIDITY_DETECTED}.
     */
    @Override
    public void generateEvent() {
        Random rand = new Random();
        double random = rand.nextDouble();
        Optional<HouseholdItem> itemOpt = Optional.empty();
        EventType type = EventType.EMPTY;
        String description = "";

        if (random < 0.05) {
            itemOpt = findApplianceInCurrentRoom(WateringSystem.class); // Assuming pipe leak might be related to watering system
            type = EventType.PIPE_LEAK;
            description = "PIPE_LEAK_DETECTED";

        } else if (random < 0.1) {
            itemOpt = findApplianceInCurrentRoom(Ventilation.class);
            type = EventType.SHOWERING;
            description = "SHOWER_HUMIDITY_HIGH";

        } else if (random < 0.15) {
            itemOpt = findApplianceInCurrentRoom(WateringSystem.class);
            type = EventType.LOW_HUMIDITY_DETECTED;
            description = "GARDEN_HUMIDITY_LOW";
        }

        if (type != EventType.EMPTY) {
            Event event = new Event(description, this.getRoom(), 20, type, itemOpt);
            notifyObservers(event);
        }
    }

}