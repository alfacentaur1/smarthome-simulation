package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.simulation.facade.SmartHomeFacade;

public class Simulation {

    private SmartHomeFacade facade;
    public Simulation(String filename,int ticks){
        this.facade = new SmartHomeFacade();
        loadDataFromFile(filename);
        facade.run(ticks);
        facade.generateReport();
    }

    private void loadDataFromFile(String path) {
    HouseConfigReader reader = new HouseConfigReader();
        House house = reader.loadHouse(path);
        facade.setHouse(house);
    }
}
