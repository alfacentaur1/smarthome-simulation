package cz.cvut.fel.omo.smarthome.model.observer;

import cz.cvut.fel.omo.smarthome.model.Event;

import java.util.ArrayList;
import java.util.List;

public interface Subject {
    void attach(Observer o);
    void detach(Observer o);
    void notifyObservers(Event event);
}
