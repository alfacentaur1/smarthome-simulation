package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.model.facade.SmartHomeFacade;
import lombok.Getter;

@Getter
public class Simulation {
    private House house;
    private SmartHomeFacade facade;
    public Simulation(String filename){
        loadDataFromFile(filename);
        this.facade = new SmartHomeFacade(this.house);
    }

    public void run(int ticks) {
        facade.run(ticks);
        this.house = facade.getHouse();
    }

    private void loadDataFromFile(String path) {
    HouseConfigReader reader = new HouseConfigReader();
        this.house = reader.loadHouse(path);
    }
}
