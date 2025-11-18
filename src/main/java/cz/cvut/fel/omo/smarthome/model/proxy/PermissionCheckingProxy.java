package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.Sensor;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.observer.Subject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class PermissionCheckingProxy implements Subject {
    private final Sensor realSubject;
    private final Map<Observer, List<EventType>> permissions = new HashMap<>();
    private static final Logger logger = Logger.getLogger(PermissionCheckingProxy.class.getName());

    public PermissionCheckingProxy(Sensor realSubject) {
        this.realSubject = realSubject;
    }

    public void grantPermission(Observer observer, EventType eventType) {
        permissions.computeIfAbsent(observer, k -> new ArrayList<>()).add(eventType);
        logger.info("Granted permission for " + eventType + " to observer " + observer.getClass().getSimpleName());
    }

    public void revokePermission(Observer observer, EventType eventType) {
        if (permissions.containsKey(observer)) {
            permissions.get(observer).remove(eventType);
            logger.info("Revoked permission for " + eventType + " from observer " + observer.getClass().getSimpleName());
        }
    }

    private boolean hasPermission(Observer observer, Event event) {
        List<EventType> allowedEvents = permissions.get(observer);
        return allowedEvents != null && allowedEvents.contains(event.getEventType());
    }

    @Override
    public void attach(Observer o) {
        realSubject.attach(o);
    }

    @Override
    public void detach(Observer o) {
        realSubject.detach(o);
        permissions.remove(o); // Clean up permissions when an observer is detached
    }

    @Override
    public void notifyObservers(Event event) {
        logger.info("Event '" + event.getEventType() + "' triggered. Checking observer permissions.");
        for (Observer observer : realSubject.getObservers()) {
            if (hasPermission(observer, event)) {
                logger.info("Observer " + observer.getClass().getSimpleName() + " has permission. Notifying.");
                observer.update(event);
            } else {
                logger.warning("Observer " + observer.getClass().getSimpleName() + " does NOT have permission for " + event.getEventType() + ". Skipping.");
            }
        }
    }
}