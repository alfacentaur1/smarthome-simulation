package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.Sensor;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

public class TemperatureInsideSensor extends Sensor {
    public TemperatureInsideSensor(String name, String model) {
        super(name, model);
    }

    @Override
    public void attach(Observer o) {

    }

    @Override
    public void detach(Observer o) {

    }

    public void notifyObservers() {
    }
    public void generateTemperatureTooHighEvent() {

    }

    public void generateTemperatureTooLowEvent() {

    }


}
