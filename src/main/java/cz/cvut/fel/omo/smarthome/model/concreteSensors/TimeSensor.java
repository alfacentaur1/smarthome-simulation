package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.CoffeeMachine;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Door;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.Room;

import java.util.Optional;
import java.util.Random;

public class TimeSensor extends Sensor {
    public TimeSensor(String name, String model, Room room) {
        super(name, model, room);
    }


    @Override
    public void generateEvent() {
        Random rand = new Random();
        double random = rand.nextDouble();

        if (random < 0.10) {
            Optional<HouseholdItem> itemOpt = findApplianceInCurrentRoom(CoffeeMachine.class);
            notifyObservers(new Event("TIME_MORNING", this.getRoom(), 10, EventType.TIME_TO_WAKE_UP, itemOpt));
        }
        else if (random < 0.15) {
            Optional<HouseholdItem> itemOpt = findApplianceInCurrentRoom(Door.class);
            notifyObservers(new Event("TIME_EVENING", this.getRoom(), 10, EventType.EVENING_MODE, itemOpt));
        }
    }
}