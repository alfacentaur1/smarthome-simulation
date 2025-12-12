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

/**
 * Visitor implementation that generates a report detailing all handled events.
 * It groups events by type, source room, and the entity (member or item) that handled them.
 * Implements the {@link EventVisitorInterface} and {@link Report} interfaces.
 */
public class EventVisitor implements Report, EventVisitorInterface {

    private final Map<EventType, EventTypeStats> stats = new HashMap<>();

    /**
     * Internal class to hold statistics about which entities handled events originating from a source.
     */
    private static class EventSourceStats {
        private final Map<String, Integer> handlerCounts = new HashMap<>();

        /**
         * Records one instance of a specific handler processing an event.
         *
         * @param handlerName The name of the entity that handled the event.
         */
        void addHandler(String handlerName) {
            handlerCounts.merge(handlerName, 1, Integer::sum);
        }

        /**
         * Gets the map of handler names to event counts.
         *
         * @return Map of handler counts.
         */
        Map<String, Integer> getHandlerCounts() {
            return handlerCounts;
        }
    }


    /**
     * Internal class to hold statistics for a specific event type, grouped by its source.
     */
    private static class EventTypeStats {
        private final Map<String, EventSourceStats> sources = new HashMap<>();

        /**
         * Records an event, specifying its source and the entity that handled it.
         *
         * @param sourceName The name of the room where the event originated.
         * @param handlerName The name of the entity that handled the event.
         */
        void recordEvent(String sourceName, String handlerName) {
            sources.computeIfAbsent(sourceName, k -> new EventSourceStats())
                    .addHandler(handlerName);
        }

        /**
         * Gets the map of source names to their handling statistics.
         *
         * @return Map of source statistics.
         */
        Map<String, EventSourceStats> getSources() {
            return sources;
        }
    }


    /**
     * Helper method to iterate through an entity's handled events and record them.
     *
     * @param handlerName The name of the entity that handled the events.
     * @param events The list of handled {@link Event}s.
     */
    private void processEvents(String handlerName, List<Event> events) {
        for (Event event : events) {
            EventType type = event.getEventType();
            String source = (event.getRoom() != null) ? event.getRoom().getName() : "Unknown Source";
            stats.computeIfAbsent(type, k -> new EventTypeStats())
                    .recordEvent(source, handlerName);
        }
    }

    /**
     * Visits a household member, recording the events they have handled.
     *
     * @param member The {@link HouseHoldMember} element.
     */
    @Override
    public void visit(HouseHoldMember member) {
        processEvents(member.getName(), member.getHandledEvents());
    }

    /**
     * Visits a household item, recording the events it has handled (mostly Appliances).
     *
     * @param item The {@link HouseholdItem} element.
     */
    @Override
    public void visit(HouseholdItem item) {
        processEvents(item.getName(), item.getHandledEvents());
    }

    /**
     * Generates and writes the Event Report to a file named 'events.txt'.
     * The report is structured by Event Type, then Source Room, then Handler.
     */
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