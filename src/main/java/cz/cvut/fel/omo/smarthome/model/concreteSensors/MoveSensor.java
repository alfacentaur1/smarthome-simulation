package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.AlarmSystem;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;

import java.util.Optional;
import java.util.Random;

public class MoveSensor extends Sensor {
    public MoveSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    @Override
    public void generateEvent() {
        Random rand = new Random();
        double x = rand.nextDouble();
        if (x < 0.001) {
            Optional<HouseholdItem> alarmOpt = findApplianceInCurrentRoom(AlarmSystem.class);
            notifyObservers(new Event("MOVEMENT_BURGLAR", this.getRoom(), 10, EventType.BURGLAR_ALARM, alarmOpt));
        }
    }
}