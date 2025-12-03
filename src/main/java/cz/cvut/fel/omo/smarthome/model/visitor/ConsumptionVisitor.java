package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class ConsumptionVisitor implements Report, ConsumptionVisitorInterface {
    private Map<String, Double> consumptionByAppliance = new HashMap<>();
    private double totalElectricity = 0;

    @Override
    public void visit(Appliance appliance) {
        double consumption = appliance.getTotalEnergyConsumed();
        consumptionByAppliance.put(appliance.getName(), consumption);
        this.totalElectricity += consumption;
    }

    public void getReport() {
        try(PrintWriter writer = new PrintWriter(new FileWriter("consumption.txt")) ) {
            writer.println("=== Consumption Report ===");
            for (String applianceName : consumptionByAppliance.keySet()) {
                double consumption = consumptionByAppliance.get(applianceName);
                writer.println("Appliance: " + applianceName + " - Consumption: " + consumption + " kWh");
            }
            writer.println("Total Electricity Consumption: " + totalElectricity + " kWh");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}