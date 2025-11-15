package cz.cvut.fel.omo.smarthome.model;


import cz.cvut.fel.omo.smarthome.model.observer.Subject;

import java.util.*;

public abstract class HouseHoldMember implements MemberActions {

    private String name;
    private int age;
    //    private final List<Appliance> allowedAppliances;
    protected final List<EventType> handledEvents;
    //    private final List<Event> canHandleEvents;
//    private final List<Event> canGenerateEvents;
    protected boolean isInAction = false;
    protected Queue<Event> queueOfEvents;
    protected Queue<Event> todoList = new PriorityQueue<>();



    protected HouseHoldMember(String name, int age) {
        this.handledEvents = new ArrayList<>();
        this.queueOfEvents = new LinkedList<>();
        this.name = name;
        this.age = age;

    }


}