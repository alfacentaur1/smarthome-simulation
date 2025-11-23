package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.simulation.facade.SmartHomeFacade;

public class Simulation {

    private SmartHomeFacade facade;


    public void run(int maxTicks, String path) {
        this.facade = new SmartHomeFacade();
        loadDataFromFile(path);
        facade.run(maxTicks);
    }

    private void loadDataFromFile(String path) {

    }
}
