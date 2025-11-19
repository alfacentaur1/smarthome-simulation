package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.House;
import cz.cvut.fel.omo.smarthome.model.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.Sensor;

import java.util.Random;

public class Simulation {
    private final House house;
    private int ticks;
    public Simulation(House house, int ticks) {
        this.house = house;
        this.ticks = 0;
    }

    //there is 30% chance to generate appliance event, 70% chance to generate member event
    public void run(int maxTicks) {
        Random rand = new Random();
        while (ticks < maxTicks) {
            double random = rand.nextDouble();
            if (random < 0.3) {
                for (Sensor sensor : house.getAllSensors()) {
                    sensor.generateEvent();
                }
            }
            else{
                for(HouseHoldMember member : house.getAllMembers()) {
                    member.generateEvent();
                }
            }
            this.handleEventAppliances();
            this.handleEventMembers();
            ticks++;
            }
        }
    private void handleEventAppliances(){
        for(Appliance appliance : house.getAllAppliances()){
            appliance.updateSimulationTick();
        }
    }
    private void handleEventMembers(){
        for(HouseHoldMember member : house.getAllMembers()){
            member.updateSimulationTick();
        }
    }
}
