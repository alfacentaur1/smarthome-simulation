package cz.cvut.fel.omo.smarthome.model;

import java.util.List;

public abstract class HouseholdItem {
    private String name;
    private String manufacturer;
    private boolean inUse;
    private List<Event> canHandleEvents;
    private String model;
    private Room room;

    public String getName() {
        return name;
    }

}
