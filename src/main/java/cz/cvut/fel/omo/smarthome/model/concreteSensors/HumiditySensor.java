package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Ventilation;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.WateringSystem;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public class HumiditySensor extends Sensor {
    public HumiditySensor(String name, String model, Room room) {
        super(name, model,room);
    }


    @Override
    public void notifyObservers(Event event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }

    @Override
    public void generateEvent() {
        Random rand = new Random();
        double random = rand.nextDouble();
        if(random < 0.05){
            generatePipeLeakEvent();
        } else if (random < 0.1) {
            generateHumidityInShowerEvent();
        } else if (random < 0.15) {
            generateHumidityInGardenEvent();
        }

    }

    private void generateHumidityInShowerEvent() {
        //find the appliance

        Optional<HouseholdItem> ventilation = findApplianceInCurrentRoom(Ventilation.class);

        Event event = new Event(
                "SHOWER_HUMIDITY_HIGH",
                this.getRoom(),
                10,
                EventType.SHOWERING,
                ventilation
                );
        notifyObservers(event);
    }


    private void generateHumidityInGardenEvent() {
        Optional<HouseholdItem> wateringSystem = findApplianceInCurrentRoom(WateringSystem.class);
        Event event = new Event(
                "GARDEN_HUMIDITY_LOW",
                this.getRoom(),
                10,
                EventType.LOW_HUMIDITY_DETECTED,
                wateringSystem
        );
        notifyObservers(event);

    }

    private void generatePipeLeakEvent() {
        Optional<HouseholdItem> wateringSystem = findApplianceInCurrentRoom(WateringSystem.class);
        Event event = new Event(
                "PIPE_LEAK_DETECTED",
                this.getRoom(),
                10,
                EventType.PIPE_LEAK,
                wateringSystem
        );
        notifyObservers(event);

    }

}
