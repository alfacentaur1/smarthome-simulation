package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class ActivityReportVisitor implements ReportVisitor {
    //TODO make as class
    private Map<String, Map<String, Integer>> usageByPerson = new HashMap<>();

    @Override
    public void visit(HouseHoldMember member) {
        for (Event event : member.getHandledEvents()) {
            event.getItemToUse().ifPresent(item -> {
                usageByPerson.putIfAbsent(member.getName(), new HashMap<>());

                Map<String, Integer> devices = usageByPerson.get(member.getName());
                String itemName = item.getName();

                devices.put(itemName, devices.getOrDefault(itemName, 0) + 1);
            });
        }
    }


    @Override
    public void getReport() {
        try(PrintWriter writer = new PrintWriter(new FileWriter("activity.txt")) ) {
            writer.println("=== Activity Report ===");
            for (String personName : usageByPerson.keySet()) {
                writer.println("Person: " + personName);
                Map<String, Integer> devices = usageByPerson.get(personName);
                for (String deviceName : devices.keySet()) {
                    int count = devices.get(deviceName);
                    writer.println("    Device: " + deviceName + " - Used: " + count + " times");
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}