package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * Visitor implementation that generates a report on member activities.
 * It tracks which household items (Appliances/Equipment) were used by each {@link HouseHoldMember}.
 * Implements the {@link ActivityReportVisitorInterface} and {@link Report} interfaces.
 */
public class ActivityReportVisitor implements Report, ActivityReportVisitorInterface {

    private final Map<String, PersonStats> stats = new HashMap<>();

    /**
     * Internal class to hold usage statistics for a single person.
     */
    private static class PersonStats {
        private final Map<String, Integer> deviceUsage = new HashMap<>();

        /**
         * Records one usage instance for a specific device.
         *
         * @param deviceName The name of the device used.
         */
        void recordDeviceUsage(String deviceName) {
            deviceUsage.merge(deviceName, 1, Integer::sum);
        }

        /**
         * Gets the map of device names to usage counts.
         *
         * @return Map of device usage statistics.
         */
        Map<String, Integer> getDeviceUsage() {
            return deviceUsage;
        }
    }


    /**
     * Visits a household member, analyzing their handled events to record device usage.
     *
     * @param member The {@link HouseHoldMember} being visited.
     */
    @Override
    public void visit(HouseHoldMember member) {
        for (Event event : member.getHandledEvents()) {
            event.getItemToUse().ifPresent(item -> {
                stats.computeIfAbsent(member.getName(), k -> new PersonStats())
                        .recordDeviceUsage(item.getName());
            });
        }
    }

    /**
     * Generates and writes the Activity Report to a file named 'activity.txt'.
     * The report details how many times each member used each device.
     */
    @Override
    public void getReport() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("activity.txt"))) {
            writer.println("=== Activity Report ===");

            for (Map.Entry<String, PersonStats> entry : stats.entrySet()) {
                String personName = entry.getKey();
                PersonStats personStats = entry.getValue();

                writer.println("Person: " + personName);

                personStats.getDeviceUsage().forEach((deviceName, count) ->
                        writer.println("    Device: " + deviceName + " - Used: " + count + " times")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}