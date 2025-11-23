package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventVisitor implements ReportVisitor {
    private Map<String, List<Event>> eventsByHandler = new HashMap<>();

    private void collect(String name, List<Event> events) {
        if (!events.isEmpty()) {
            eventsByHandler.put(name, new ArrayList<>(events));
        }
    }

    @Override
    public void visit(HouseHoldMember member) {
        collect(member.getName(), member.getHandledEvents());
    }

    @Override
    public void visit(HouseholdItem item) {
        collect(item.getName(), item.getHandledEvents());
    }

    @Override public void visit(Room room) {}
    @Override public void visit(Sensor sensor) {}

    @Override
    public void getReport() {
        System.out.println("\n--- Event Report (Grouped by Handler) ---");
    }
}