package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.Sensor;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

public class MoveSensor extends Sensor {
    @Override
    public void attach(Observer o) {

    }

    @Override
    public void detach(Observer o) {

    }

    public void notifyObservers() {
        Event event = new Event("FridgeSensor Event",
                new Room(),
                10,
                EventType.FRIDGE_EMPTY);
        for (Observer o : observers) {
            o.update(event);}
    }
    public void generateMoveInLivingRoomEvent() {

    }

    public void generateMoveInKitchenEvent() {

    }

    public void generateMoveInBedroomEvent() {

    }

    public void generateMoveInGardenEvent() {

    }

    public void generateNoMoveInHouseEvent() {

    }
}
