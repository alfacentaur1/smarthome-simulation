package cz.cvut.fel.omo.smarthome.model.observer;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

public interface Subject {
    void attach(Observer o);
    void detach(Observer o);
    void notifyObservers(Event event);
}
