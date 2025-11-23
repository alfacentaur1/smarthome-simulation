package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventVisitor implements ReportVisitor {
    private Map<EventType, Map<String, Map<String, Integer>>> buffer = new HashMap<>();


    private void processEvents(String handlerName, List<Event> events) {
        for (Event event : events) {
            EventType type = event.getEventType();
            String source = (event.getRoom() != null) ? event.getRoom().getName() : "Unknown Source";
            buffer.putIfAbsent(type, new HashMap<>());
            Map<String, Map<String, Integer>> sourceMap = buffer.get(type);

            sourceMap.putIfAbsent(source, new HashMap<>());
            Map<String, Integer> targetMap = sourceMap.get(source);

            targetMap.put(handlerName, targetMap.getOrDefault(handlerName, 0) + 1);
        }
    }

    @Override
    public void visit(HouseHoldMember member) {
        processEvents(member.getName(), member.getHandledEvents());
    }

    @Override
    public void visit(HouseholdItem item) {
        processEvents(item.getName(), item.getHandledEvents());
    }

    @Override public void visit(Room room) {}
    @Override public void visit(Sensor sensor) {}

    @Override
    public void getReport() {
        try(PrintWriter writer = new PrintWriter(new FileWriter("events.txt")) ) {
            writer.println("=== Event Report ===");
            for (EventType type : buffer.keySet()) {
                writer.println("Event Type: " + type);
                Map<String, Map<String, Integer>> sourceMap = buffer.get(type);
                for (String source : sourceMap.keySet()) {
                    writer.println("  Source: " + source);
                    Map<String, Integer> targetMap = sourceMap.get(source);
                    for (String handler : targetMap.keySet()) {
                        int count = targetMap.get(handler);
                        writer.println("    Handler: " + handler + " - Handled: " + count + " times");
                    }
                }
            }


        }catch(Exception e){
            e.printStackTrace();
        }
    }
}