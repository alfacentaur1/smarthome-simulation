package cz.cvut.fel.omo.smarthome.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public abstract class HouseholdItem {
    private String name;
    private String manufacturer;
    private boolean inUse;
    private List<Event> handledEvents = new ArrayList<>();
    private String model;
    private Room room;
    @Getter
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

    public Room getRoom() {
        return room;
    }

    public boolean isInUse() {
        return inUse;
    }

    public void setInUse(boolean inUse) {
        this.inUse = inUse;
    }

    public void decreaseUsageLifetime() {
        this.usageLifetime--;
    }

    public void repair() {
        this.usageLifetime = 10;
    }

    public void resetUsageLifetime() {
        this.usageLifetime = 10;
    }

}