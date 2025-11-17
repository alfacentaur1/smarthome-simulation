package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.Sensor;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

public class HumiditySensor extends Sensor {
    @Override
    public void attach(Observer o) {

    }

    @Override
    public void detach(Observer o) {

    }

    @Override
    public void notifyObservers() {
        Event event = new Event("FridgeSensor Event",
                new Room(),
                10,
                EventType.FRIDGE_EMPTY);
        for (Observer o : observers) {
            o.update(event);}
    }
    public void generateHumidityInShowerEvent() {

    }

    public void generateHumidityInKitchenEvent() {

    }

    public void generateHumidityInGardenEvent() {

    }

    public void generatePipeLeakEvent() {

    }

    public void generateSoilDryEvent() {

    }

}
