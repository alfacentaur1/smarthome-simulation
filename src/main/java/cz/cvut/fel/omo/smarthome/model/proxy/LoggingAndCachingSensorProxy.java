package cz.cvut.fel.omo.smarthome.model.proxy;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Sensor;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;

import java.util.logging.Logger;

public class LoggingAndCachingSensorProxy implements SensorInterface {
    private final Sensor realSensor;
    private double cachedValue;
    private long lastReadTimestamp;

    private static final long CACHE_TIMEOUT_MS = 1000; // 1 second
    private static final Logger logger = Logger.getLogger(LoggingAndCachingSensorProxy.class.getName());

    public LoggingAndCachingSensorProxy(Sensor realSensor) {
        this.realSensor = realSensor;
        this.lastReadTimestamp = -1; //cache is initially invalid
    }

    private boolean isCacheValid() {
        return System.currentTimeMillis() - lastReadTimestamp < CACHE_TIMEOUT_MS;
    }

    @Override
    public double readValue() {
        logger.info("Request to read value from sensor: " + realSensor.getName());
        if (isCacheValid()) {
            logger.info("Returning cached value: " + cachedValue);
            return cachedValue;
        } else {
            logger.info("Cache invalid or expired. Reading from real sensor.");
            cachedValue = realSensor.readValue();
            lastReadTimestamp = System.currentTimeMillis();
            logger.info("New value read and cached: " + cachedValue);
            return cachedValue;
        }
    }

    @Override
    public String getName() {
        return realSensor.getName();
    }

    @Override
    public void attach(Observer o) {
        realSensor.attach(o);
    }

    @Override
    public void detach(Observer o) {
        realSensor.detach(o);
    }

    @Override
    public void notifyObservers(Event event) {
        realSensor.notifyObservers(event);
    }
}