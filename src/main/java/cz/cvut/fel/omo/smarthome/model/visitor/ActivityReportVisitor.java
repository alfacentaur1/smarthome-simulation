package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActivityReportVisitor implements ReportVisitor {
    private Map<String, List<Event>> eventsByHandler = new HashMap<>();

    private void collectEvents(String name, List<Event> handledEvents) {
        if (!handledEvents.isEmpty()) {
            eventsByHandler.put(name, new ArrayList<>(handledEvents));
        }
    }

    @Override
    public void visit(HouseHoldMember member) {
        collectEvents(member.getName(), member.getHandledEvents());
    }

    @Override
    public void visit(HouseholdItem item) {
        collectEvents(item.getName(), item.getHandledEvents());
    }

    @Override public void visit(Room room) {}
    @Override public void visit(Sensor sensor) {}

    @Override
    public void getReport() {
        System.out.println("=== Activity Report ===");
        for (String handlerName : eventsByHandler.keySet()) {
            System.out.println("Handler: " + handlerName);
            List<Event> events = eventsByHandler.get(handlerName);
            Map<EventType, Integer> counts = new HashMap<>();

            for (Event e : events) {
                counts.put(e.getEventType(), counts.getOrDefault(e.getEventType(), 0) + 1);
            }
            counts.forEach((type, count) ->
                    System.out.println("  Event: " + type + " - Count: " + count)
            );
        }
    }
}