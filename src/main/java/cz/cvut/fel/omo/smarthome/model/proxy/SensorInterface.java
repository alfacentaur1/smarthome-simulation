package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.observer.Subject;

public interface SensorInterface extends Subject {

    String name = "";
    String model = "";
    Room room = null;

    public void attach(Observer observer);

    public void detach(Observer observer);

     double readValue();

     String getName();

}
