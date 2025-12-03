package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventVisitor implements Report, EventVisitorInterface {

    private final Map<EventType, EventTypeStats> stats = new HashMap<>();
    private static class EventSourceStats {
        private final Map<String, Integer> handlerCounts = new HashMap<>();

        void addHandler(String handlerName) {
            handlerCounts.merge(handlerName, 1, Integer::sum);
        }

        Map<String, Integer> getHandlerCounts() {
            return handlerCounts;
        }
    }


    private static class EventTypeStats {
        private final Map<String, EventSourceStats> sources = new HashMap<>();

        void recordEvent(String sourceName, String handlerName) {
            sources.computeIfAbsent(sourceName, k -> new EventSourceStats())
                    .addHandler(handlerName);
        }

        Map<String, EventSourceStats> getSources() {
            return sources;
        }
    }


    private void processEvents(String handlerName, List<Event> events) {
        for (Event event : events) {
            EventType type = event.getEventType();
            String source = (event.getRoom() != null) ? event.getRoom().getName() : "Unknown Source";
            stats.computeIfAbsent(type, k -> new EventTypeStats())
                    .recordEvent(source, handlerName);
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

    @Override
    public void getReport() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("events.txt"))) {
            writer.println("=== Event Report ===");

            for (Map.Entry<EventType, EventTypeStats> typeEntry : stats.entrySet()) {
                writer.println("Event Type: " + typeEntry.getKey());

                EventTypeStats typeStats = typeEntry.getValue();

                for (Map.Entry<String, EventSourceStats> sourceEntry : typeStats.getSources().entrySet()) {
                    writer.println("  Source: " + sourceEntry.getKey());

                    EventSourceStats sourceStats = sourceEntry.getValue();
                    sourceStats.getHandlerCounts().forEach((handler, count) ->
                            writer.println("    Handler: " + handler + " - Handled: " + count + " times")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}