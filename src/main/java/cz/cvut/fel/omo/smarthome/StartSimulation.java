package cz.cvut.fel.omo.smarthome;

import cz.cvut.fel.omo.smarthome.model.visitor.ActivityReportVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.ConsumptionVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.EventVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.HouseConfigVisitor;
import cz.cvut.fel.omo.smarthome.simulation.House;
import cz.cvut.fel.omo.smarthome.simulation.Simulation;
import lombok.extern.java.Log;

/**
 * Main entry point for the Smart Home simulation.
 * Configures the simulation, runs it, and generates reports using Visitors.
 */
@Log
public class StartSimulation {
    private static final int TICKS = 50;
    private static final String FILE_NAME = "config.txt";

    public static void main(String[] args) {

        // 3. Run Simulation
        log.info(">> Starting Simulation...");
        Simulation simulation = new Simulation(FILE_NAME);
        House house = simulation.getHouse();

        // A. Configuration Report
        HouseConfigVisitor configVisitor = new HouseConfigVisitor();
        house.accept(configVisitor);
        configVisitor.getReport();

        simulation.run(TICKS);
        log.info(">> Simulation Finished.");

        // 4. Generate Reports using Visitors
        log.info(">> Generating Reports...");

        // B. Event Report
        EventVisitor eventVisitor = new EventVisitor();
        house.accept(eventVisitor);
        eventVisitor.getReport();

        // C. Consumption Report
        ConsumptionVisitor consumptionVisitor = new ConsumptionVisitor();
        house.accept(consumptionVisitor);
        consumptionVisitor.getReport();

        // D. Activity Report
        ActivityReportVisitor activityVisitor = new ActivityReportVisitor();
        house.accept(activityVisitor);
        activityVisitor.getReport();

        log.info(">> Reports generated in project root folder.");
    }
}