package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.*;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventVisitor implements ReportVisitor{
    private Map<String, List<Event>> eventsByHandler;
    public EventVisitor() {}

    /**
     * extract it to this method, so we can use inline visit
     * in events by handler map, we store the name of the member/appliance as key
     * and the list of events they handled as value
     **/
    private void collectEvents(HouseHoldMember member) {
        eventsByHandler.put(member.getName(), new ArrayList<>(member.getHandledEvents()));
    }

    /**
     * extract it to this method, so we can use inline visit
     * in events by handler map, we store the name of the member/appliance as key
     * and the list of events they handled as value
     **/
    private void collectEvents(Appliance appliance) {
        eventsByHandler.put(appliance.getName(), new ArrayList<>(appliance.getHandledEvents()));
    }

    @Override public void visit(Mom mom) { collectEvents(mom); }
    @Override public void visit(Dad dad) { collectEvents(dad); }
    @Override public void visit(Son son) { collectEvents(son); }
    @Override public void visit(Daughter daughter) { collectEvents(daughter); }
    @Override public void visit(Granny granny) { collectEvents(granny); }
    @Override public void visit(Pet pet) { collectEvents(pet); }


    @Override public void visit(HeatingSystem heater) { collectEvents(heater); }
    @Override public void visit(Fridge fridge) { collectEvents(fridge); }
    @Override public void visit(AlarmSystem alarm) { collectEvents(alarm); }
    @Override public void visit(Blinds blinds) { collectEvents(blinds); }
    @Override public void visit(CoffeeMachine coffee) { collectEvents(coffee); }
    @Override public void visit(Door door) { collectEvents(door); }
    @Override public void visit(LightningSystem lights) { collectEvents(lights); }
    @Override public void visit(PetFeeder feeder) { collectEvents(feeder); }
    @Override public void visit(Ventilation ventilation) { collectEvents(ventilation); }
    @Override public void visit(WateringSystem watering) { collectEvents(watering); }

    @Override
    public void getReport() {
        System.out.println("\n--- Event Report (Grouped by Handler) ---");

        for (String handlerName : eventsByHandler.keySet() ) {
            System.out.println("\n=== Handler: " + handlerName + " ===");
            List<Event> events = eventsByHandler.get(handlerName);

            if (events.isEmpty()) {
                System.out.println("  No events handled.");
            } else {
                Map<EventType, Integer> counts = new HashMap<>();
                for (Event event : events) {
                    counts.put(event.getEventType(), counts.getOrDefault(event.getEventType(), 0) + 1);
                }

                for (Map.Entry<EventType, Integer> countEntry : counts.entrySet()) {
                    System.out.println("  - " + countEntry.getKey() + ": " + countEntry.getValue() + "x");
                }
            }
        }
    }
}
