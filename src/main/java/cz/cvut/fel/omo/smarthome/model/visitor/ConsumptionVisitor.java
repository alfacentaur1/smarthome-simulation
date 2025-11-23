package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;
import cz.cvut.fel.omo.smarthome.simulation.Room;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class ConsumptionVisitor implements ReportVisitor {
    private Map<String, Integer> consumptionByAppliance = new HashMap<>();
    private int totalElectricity = 0;

    @Override
    public void visit(HouseholdItem item) {
        if (item instanceof Appliance appliance) {
            int consumption = appliance.getTotalEnergyConsumed();
            consumptionByAppliance.put(appliance.getName(), consumption);
            this.totalElectricity += consumption;
        }
    }

    @Override public void visit(Room room) {}
    @Override public void visit(HouseHoldMember member) {}
    @Override public void visit(Sensor sensor) {}

    @Override
    public void getReport() {
        try(PrintWriter writer = new PrintWriter(new FileWriter("consumption.txt")) ) {
            writer.println("=== Consumption Report ===");
            for (String applianceName : consumptionByAppliance.keySet()) {
                int consumption = consumptionByAppliance.get(applianceName);
                writer.println("Appliance: " + applianceName + " - Consumption: " + consumption + " kWh");
            }
            writer.println("Total Electricity Consumption: " + totalElectricity + " kWh");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}