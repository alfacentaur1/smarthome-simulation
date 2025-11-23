package cz.cvut.fel.omo.smarthome.model.sensor;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

import java.util.Optional;
import java.util.Random;

public class SmokeSensor extends Sensor {

    public SmokeSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    @Override
    public void generateEvent() {
        //logic to detect smoke
        boolean smokeDetected = new Random().nextDouble() < 0.01; // 1% chance per tick
        if (smokeDetected) {
            System.out.println("SENSOR: Smoke detected by " + getName());
            Event fireEvent = new Event("FIRE_ALARM", getRoom(), 1, EventType.FIRE_ALARM, Optional.empty());
            notifyObservers(fireEvent);
        }
    }

    @Override
    public void notifyObservers(Event event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
}