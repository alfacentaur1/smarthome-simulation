package cz.cvut.fel.omo.smarthome.model.observer;

import cz.cvut.fel.omo.smarthome.model.Event;

public interface Observer {
    void update(Event event);
}
