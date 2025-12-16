package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import lombok.extern.java.Log;

import java.util.Optional;
import java.util.Random;

/**
 * Concrete implementation of a sensor that detects smoke or fire.
 * Generates a high-priority {@code FIRE_ALARM} event upon detection.
 */
@Log
public class SmokeSensor extends Sensor {

    /**
     * Constructs a new SmokeSensor.
     *
     * @param name The sensor's name.
     * @param model The sensor's model.
     * @param room The room location.
     */
    public SmokeSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    /**
     * Generates a {@code FIRE_ALARM} event based on a very small random chance.
     * The event is broadcast to all attached observers.
     */
    @Override
    public void generateEvent() {
        //logic to detect smoke
        boolean smokeDetected = new Random().nextDouble() < 0.0001; // 1% chance per tick
        if (smokeDetected) {
            log.info("SENSOR: Smoke detected by " + getName());
            // High priority ensures it is handled quickly
            Event fireEvent = new Event("FIRE_ALARM", getRoom(), 30, EventType.FIRE_ALARM, Optional.empty());
            notifyObservers(fireEvent);
        }
    }

}