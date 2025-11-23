package cz.cvut.fel.omo.smarthome;

import cz.cvut.fel.omo.smarthome.model.visitor.ActivityReportVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.ConsumptionVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.EventVisitor;
import cz.cvut.fel.omo.smarthome.model.visitor.HouseConfigVisitor;
import cz.cvut.fel.omo.smarthome.simulation.House;
import cz.cvut.fel.omo.smarthome.simulation.HouseConfigReader;
import cz.cvut.fel.omo.smarthome.simulation.facade.SmartHomeFacade;
import lombok.extern.java.Log;

@Log
public class Main {
    public static void main(String[] args) {
        HouseConfigReader loader = new HouseConfigReader();
        log.info(">> Loading configuration...");
        House house = loader.loadHouse("house_config.txt");

        log.info(">> Initializing Observers & Facade...");
        SmartHomeFacade facade = new SmartHomeFacade(house);

        // 3. Run Simulation
        log.info(">> Starting Simulation...");
        facade.run(20);
        log.info(">> Simulation Finished.");

        // 4. Generate Reports using Visitors
        log.info(">> Generating Reports...");

        // A. Configuration Report
        HouseConfigVisitor configVisitor = new HouseConfigVisitor();
        house.collectData(configVisitor);
        configVisitor.getReport();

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