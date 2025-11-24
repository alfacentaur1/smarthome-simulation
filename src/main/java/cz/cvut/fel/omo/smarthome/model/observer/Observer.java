package cz.cvut.fel.omo.smarthome.model.observer;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

public interface Observer {
    void update(Event event);
}
