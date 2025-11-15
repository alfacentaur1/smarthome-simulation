package cz.cvut.fel.omo.smarthome.model;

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
