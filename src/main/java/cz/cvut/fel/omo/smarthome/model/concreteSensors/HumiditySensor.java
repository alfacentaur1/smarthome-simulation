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

public class HumiditySensor extends Sensor {
    public HumiditySensor(String name, String model, Room room) {
        super(name, model, room);
    }

    @Override
    public void generateEvent() {
        Random rand = new Random();
        double random = rand.nextDouble();
        Optional<HouseholdItem> itemOpt = Optional.empty();
        EventType type = EventType.EMPTY;
        String description = "";

        if (random < 0.05) {
            itemOpt = findApplianceInCurrentRoom(WateringSystem.class);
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