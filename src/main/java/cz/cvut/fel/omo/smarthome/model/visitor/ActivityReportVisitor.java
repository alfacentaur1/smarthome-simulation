package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class ActivityReportVisitor implements ReportVisitor {

    private final Map<String, PersonStats> stats = new HashMap<>();

    private static class PersonStats {
        private final Map<String, Integer> deviceUsage = new HashMap<>();

        void recordDeviceUsage(String deviceName) {
            deviceUsage.merge(deviceName, 1, Integer::sum);
        }

        Map<String, Integer> getDeviceUsage() {
            return deviceUsage;
        }
    }


    public void visit(HouseHoldMember member) {
        for (Event event : member.getHandledEvents()) {
            event.getItemToUse().ifPresent(item -> {
                stats.computeIfAbsent(member.getName(), k -> new PersonStats())
                        .recordDeviceUsage(item.getName());
            });
        }
    }

    @Override
    public void visit(Element element) {

    }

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