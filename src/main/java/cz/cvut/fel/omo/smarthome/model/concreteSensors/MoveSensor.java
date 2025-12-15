package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.AlarmSystem;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;

import java.util.Optional;
import java.util.Random;

/**
 * Concrete implementation of a sensor that detects movement.
 * Primarily used to detect unauthorized movement and trigger a burglar alarm.
 */
public class MoveSensor extends Sensor {
    /**
     * Constructs a new MoveSensor.
     *
     * @param name The sensor's name.
     * @param model The sensor's model.
     * @param room The room location.
     */
    public MoveSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    /**
     * Generates a {@code BURGLAR_ALARM} event based on a very small random chance,
     * simulating unauthorized movement detection.
     * The event targets the {@link AlarmSystem} in the current room.
     */
    @Override
    public void generateEvent() {
        Random rand = new Random();
        double x = rand.nextDouble();
        if (x < 0.0001) {
            Optional<HouseholdItem> alarmOpt = findApplianceInCurrentRoom(AlarmSystem.class);
            notifyObservers(new Event("MOVEMENT_BURGLAR", this.getRoom(), 10, EventType.BURGLAR_ALARM, alarmOpt));
        }
    }
}