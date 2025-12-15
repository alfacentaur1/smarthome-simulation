package cz.cvut.fel.omo.smarthome.model.concreteSensors;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.CoffeeMachine;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Door;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.Room;

import java.util.Optional;
import java.util.Random;

/**
 * Concrete implementation of a sensor that simulates time-based events (scheduling).
 * Generates events related to morning wake-up and evening mode, targeting appliances like coffee machines and doors.
 */
public class TimeSensor extends Sensor {
    /**
     * Constructs a new TimeSensor.
     *
     * @param name The sensor's name.
     * @param model The sensor's model.
     * @param room The room location (often a general or main room).
     */
    public TimeSensor(String name, String model, Room room) {
        super(name, model, room);
    }


    /**
     * Generates time-based events based on random chance, simulating schedule triggers.
     * Events include {@code TIME_TO_WAKE_UP} (targets coffee machine) and {@code EVENING_MODE} (targets door).
     */
    @Override
    public void generateEvent() {
        Random rand = new Random();
        double random = rand.nextDouble();

        if (random < 0.10) {
            // Morning wake-up time
            Optional<HouseholdItem> itemOpt = findApplianceInCurrentRoom(CoffeeMachine.class);
            notifyObservers(new Event("TIME_MORNING", this.getRoom(), 10, EventType.TIME_TO_WAKE_UP, itemOpt));
        }
        else if (random < 0.15) {
            // Evening/night time
            Optional<HouseholdItem> itemOpt = findApplianceInCurrentRoom(Door.class);
            notifyObservers(new Event("TIME_EVENING", this.getRoom(), 10, EventType.EVENING_MODE, itemOpt));
        }
    }
}