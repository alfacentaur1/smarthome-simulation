package cz.cvut.fel.omo.smarthome.model;


import java.util.List;
import java.util.Queue;
import java.util.LinkedList;

public abstract class HouseHoldMember {

    private String name;
    private int age;
    private final List<Appliance> allowedAppliances;
    private final List<Event> handledEvents;
    private final List<Event> canHandleEvents;
    private final List<Event> canGenerateEvents;

    protected Queue<Event> queueOfEvents;


    protected HouseHoldMember(List<Appliance> allowedAppliances, List<Event> handledEvents, List<Event> canHandleEvents, List<Event> canGenerateEvents) {
        this.allowedAppliances = allowedAppliances;
        this.handledEvents = handledEvents;
        this.canHandleEvents = canHandleEvents;
        this.canGenerateEvents = canGenerateEvents;
    }
}