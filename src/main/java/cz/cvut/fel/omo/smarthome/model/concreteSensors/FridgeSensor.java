package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.Sensor;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

public class FridgeSensor extends Sensor {
    private void generateFridgeEmptyEvent() {

    }

    private void generateItemLowEvent() {

    }

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
//        Event event = new Event(
//                "FridgeSensor Event",
//                new Room(),
//                10,
//                EventType.FRIDGE_EMPTY,
//                null
//        );
//        for (Observer o : observers) {
//            o.update(event);
//        }
    }
}
