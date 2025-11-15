package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.PowerConsumption;

import java.io.Serializable;
import java.util.List;

public abstract class Appliance extends HouseholdItem implements PowerConsumption {
    private int powerConsumption;
    private int totalEnergyConsumed;
    private List<Event> canHandleEvents;
    private List<Event> queueOfEvents;
    private List<Event> handledEvents;

    @Override
    public int getPowerConsumption() {
        return powerConsumption;
    }
}
