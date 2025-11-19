package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.simulation.facade.SmartHomeFacade;

public class Simulation {

    private SmartHomeFacade facade;

    public void run(int maxTicks) {
        facade.run(maxTicks);
    }
}
