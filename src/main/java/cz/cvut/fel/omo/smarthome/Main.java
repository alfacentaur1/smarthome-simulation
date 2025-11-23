package cz.cvut.fel.omo.smarthome;

import cz.cvut.fel.omo.smarthome.simulation.Simulation;

public class Main {
    public static void main(String[] args) {
        Simulation simulation = new Simulation("src/main/java/cz/cvut/fel/omo/smarthome/simulation/house_config.txt",5);
    }
}