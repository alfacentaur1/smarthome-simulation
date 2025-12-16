package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * Visitor implementation that calculates and reports the total electricity consumption
 * for all appliances in the house.
 * Implements the {@link ConsumptionVisitorInterface} and {@link Report} interfaces.
 */
public class ConsumptionVisitor implements Report, ConsumptionVisitorInterface {
    private final Map<String, Double> consumptionByAppliance = new HashMap<>();
    private double totalElectricity = 0;

    /**
     * Visits an appliance, records its total energy consumed, and adds it to the grand total.
     *
     * @param appliance The {@link Appliance} element being visited.
     */
    @Override
    public void visit(Appliance appliance) {
        double consumption = appliance.getTotalEnergyConsumed();
        consumptionByAppliance.put(appliance.getName(), consumption);
        this.totalElectricity += consumption;
    }

    /**
     * Generates and writes the Consumption Report to a file named 'consumption.txt'.
     * The report details consumption per appliance and the total house consumption.
     */
    public void getReport() {
        try(PrintWriter writer = new PrintWriter(new FileWriter("consumption.txt")) ) {
            writer.println("=== Consumption Report ===");
            for (String applianceName : consumptionByAppliance.keySet()) {
                double consumption = consumptionByAppliance.get(applianceName);
                writer.println("Appliance: " + applianceName + " - Consumption: " + String.format("%.2f", consumption) + " kWh");
            }
            writer.println("Total Electricity Consumption: " + String.format("%.2f", totalElectricity) + " kWh");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}