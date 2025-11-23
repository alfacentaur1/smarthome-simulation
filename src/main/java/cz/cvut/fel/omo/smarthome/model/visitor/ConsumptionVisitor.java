package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.*;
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
        System.out.println("--- Consumption Report (Electricity) ---");
        consumptionByAppliance.forEach((name, data) ->
                System.out.println("Appliance: " + name + " -> " + data + " Wh")
        );
        System.out.println("-------------------------------------------");
        System.out.println("TOTAL ELECTRICITY: " + totalElectricity + " Wh");
        System.out.println("-------------------------------------------");
    }
}