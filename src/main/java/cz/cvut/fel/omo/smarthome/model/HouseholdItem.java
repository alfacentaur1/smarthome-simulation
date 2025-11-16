package cz.cvut.fel.omo.smarthome.model;

import java.util.ArrayList;
import java.util.List;

public abstract class HouseholdItem {
    private String name;
    private String manufacturer;
    private boolean inUse;
    private List<Event> handledEvents = new ArrayList<>();
    private String model;
    private Room room;
    private int usageLifetime;

    public HouseholdItem(String name, String manufacturer, String model, Room room) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.model = model;
        this.room = room;
        this.inUse = false;
        this.usageLifetime = 10;
    }

    public String getName() {
        return name;
    }

    public boolean isInUse() {
        return inUse;
    }

    public void decreaseUsageLifetime() {
        this.usageLifetime--;
    }

    public void repair() {
        this.usageLifetime = 10;
    }



}
