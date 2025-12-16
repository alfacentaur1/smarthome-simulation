package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.model.facade.SmartHomeFacade;
import lombok.Getter;

/**
 * Main class for running the smart home simulation.
 * It initializes the house structure and uses the {@link SmartHomeFacade} to run the simulation loop.
 */
@Getter
public class Simulation {
    private House house;
    private final SmartHomeFacade facade;

    /**
     * Constructs the simulation, loading house configuration from a file and initializing the facade.
     *
     * @param filename The path to the house configuration file.
     */
    public Simulation(String filename){
        loadDataFromFile(filename);
        this.facade = new SmartHomeFacade(this.house);
    }

    /**
     * Runs the simulation loop for a specified number of ticks.
     *
     * @param ticks The number of simulation steps to run.
     */
    public void run(int ticks) {
        facade.run(ticks);
        this.house = facade.getHouse();
    }

    /**
     * Loads the house data from the specified configuration file path using {@link HouseConfigReader}.
     *
     * @param path The path to the configuration file.
     */
    private void loadDataFromFile(String path) {
        HouseConfigReader reader = new HouseConfigReader();
        this.house = reader.loadHouse(path);
    }
}