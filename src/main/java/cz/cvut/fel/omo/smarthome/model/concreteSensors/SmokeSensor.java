package cz.cvut.fel.omo.smarthome.model.sensor;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.Sensor;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

import java.util.Optional;
import java.util.Random;

public class SmokeSensor extends Sensor {

    public SmokeSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    @Override
    public Optional<Event> generateEvent() {
        //logic to detect smoke
        boolean smokeDetected = new Random().nextDouble() < 0.01; // 1% chance per tick
        if (smokeDetected) {
            System.out.println("SENSOR: Smoke detected by " + getName());
            Event fireEvent = new Event("FIRE_ALARM", getRoom(), 1, EventType.FIRE_ALARM, Optional.empty());
            notifyObservers(fireEvent); //notify observer if needed
            return Optional.of(fireEvent); //return event to the Facade
        }
        return Optional.empty();
    }

    @Override
    public void notifyObservers(Event event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
}