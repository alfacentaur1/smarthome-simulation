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

public class TemperatureInsideSensor extends Sensor {
    public TemperatureInsideSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    @Override
    public void notifyObservers(Event event) {

    }

    @Override
    public void generateEvent() {
        Random rand = new Random();
        double random = rand.nextDouble();
        if (random < 0.05) {
            Optional<HouseholdItem> heatingOpt = findApplianceInCurrentRoom(HeatingSystem.class);
            notifyObservers(new Event("TEMP_LOW_COLD", this.getRoom(), 10, EventType.TEMPERATURE_LOW, heatingOpt));
        }
        else if (random < 0.1) {
            Optional<HouseholdItem> ventOpt = findApplianceInCurrentRoom(Ventilation.class);
            notifyObservers(new Event("TEMP_HIGH_HOT", this.getRoom(), 10, EventType.TEMPERATURE_HIGH, ventOpt));
        }
    }
}