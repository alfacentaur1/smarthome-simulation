package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActivityReportVisitor implements ReportVisitor {

    private Map<String, List<Event>> eventsByHandler;

    public ActivityReportVisitor() {
        this.eventsByHandler = new HashMap<>();
    }

    /**
     * extract it to this method, so we can use inline visit
     * in events by handler map, we store the name of the member/appliance as key
     * and the list of events they handled as value
    **/
    private void collectEvents(HouseHoldMember member) {
        eventsByHandler.put(member.getName(), new ArrayList<>(member.getHandledEvents()));
    }



    @Override public void visit(Mom mom) { collectEvents(mom); }
    @Override public void visit(Dad dad) { collectEvents(dad); }
    @Override public void visit(Son son) { collectEvents(son); }
    @Override public void visit(Daughter daughter) { collectEvents(daughter); }
    @Override public void visit(Granny granny) { collectEvents(granny); }
    @Override public void visit(Pet pet) { collectEvents(pet); }


    @Override public void visit(HeatingSystem heater) {}
    @Override public void visit(Fridge fridge) { }
    @Override public void visit(AlarmSystem alarm) {}
    @Override public void visit(Blinds blinds) {}
    @Override public void visit(CoffeeMachine coffee) {}
    @Override public void visit(Door door) {}
    @Override public void visit(LightningSystem lights) {}
    @Override public void visit(PetFeeder feeder) { }
    @Override public void visit(Ventilation ventilation) {}
    @Override public void visit(WateringSystem watering) {}

    /**
     * Generates and prints the activity report
     * Loops through the collected events and displays them grouped by handler
     */
    @Override
    public void getReport(){
        System.out.println("=== Activity Report ===");
        for(String handlerName : eventsByHandler.keySet()){
            System.out.println("Handler: " + handlerName);
            List<Event> handledEvents = eventsByHandler.get(handlerName);
            Map<EventType, Integer> eventCount = new HashMap<>();
            for(Event event : handledEvents){
                eventCount.put(event.getEventType(),
                        eventCount.getOrDefault(event.getEventType(), 0) + 1);
            }
            for(EventType eventType : eventCount.keySet()){
                System.out.println("  Event: " + eventType + " - Count: " + eventCount.get(eventType));
            }
        }
    }
}
