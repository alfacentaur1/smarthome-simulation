package cz.cvut.fel.omo.smarthome;

import cz.cvut.fel.omo.smarthome.model.visitor.ActivityReportVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.ConsumptionVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.EventVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.HouseConfigVisitor;
import cz.cvut.fel.omo.smarthome.simulation.House;
import cz.cvut.fel.omo.smarthome.simulation.Simulation;
import lombok.extern.java.Log;

@Log
public class StartSimulation {
    private static int ticks = 50;
    private static String fileName = "config.txt";
    public static void main(String[] args) {

        // 3. Run Simulation
        log.info(">> Starting Simulation...");
        Simulation simulation = new Simulation(fileName);
        House house = simulation.getHouse();
        simulation.run(ticks);
        log.info(">> Simulation Finished.");

        // 4. Generate Reports using Visitors
        log.info(">> Generating Reports...");

        // A. Configuration Report

        // B. Event Report
        EventVisitor eventVisitor = new EventVisitor();
        house.collectData(eventVisitor);
        eventVisitor.getReport();

        // C. Consumption Report
        ConsumptionVisitor consumptionVisitor = new ConsumptionVisitor();
        house.collectData(consumptionVisitor);
        consumptionVisitor.getReport();

        // D. Activity Report
        ActivityReportVisitor activityVisitor = new ActivityReportVisitor();
        house.collectData(activityVisitor);
        activityVisitor.getReport();

        log.info(">> Reports generated in project root folder.");

    }

}