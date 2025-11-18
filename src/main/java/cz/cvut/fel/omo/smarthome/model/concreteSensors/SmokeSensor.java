package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.AlarmSystem;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Ventilation;

import java.util.Optional;
import java.util.Random;

public class SmokeSensor extends Sensor {
    public SmokeSensor(String name, String model, Room room) {
        super(name, model, room);
    }

    @Override
    public void generateEvent() {
        Random rand = new Random();
        if (rand.nextDouble() < 0.01) {
            Optional<HouseholdItem> alarmOpt = findApplianceInCurrentRoom(AlarmSystem.class);

            if (alarmOpt.isEmpty()) {
                alarmOpt = findApplianceInCurrentRoom(Ventilation.class);
            }

            notifyObservers(new Event("SMOKE_FIRE_ALARM", this.getRoom(), 10, EventType.FIRE_ALARM, alarmOpt));
        }
    }
}