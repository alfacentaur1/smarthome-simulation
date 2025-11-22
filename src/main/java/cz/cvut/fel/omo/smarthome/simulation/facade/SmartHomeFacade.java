package cz.cvut.fel.omo.smarthome.simulation.facade;

import cz.cvut.fel.omo.smarthome.model.*;

import java.util.Optional;
import java.util.Random;

public class SmartHomeFacade {
    private final House house;
    private int ticks;

    public SmartHomeFacade(House house, int ticks) {
        this.house = house;
        this.ticks = 0;
    }

    public void run(int maxTicks) {
        Random rand = new Random();
        while (ticks < maxTicks) {
            System.out.println("--- Tick " + ticks + " ---");
            double random = rand.nextDouble();
            if (random < 0.3) {
                for (Sensor sensor : house.getAllSensors()) {
                    Optional<Event> eventOpt = sensor.generateEvent();
                    eventOpt.ifPresent(this::handleGlobalEvent);
                }
            } else {
                for (HouseHoldMember member : house.getAllMembers()) {
                    Optional<Event> eventOpt = member.generateEvent();
                    eventOpt.ifPresent(this::handleGlobalEvent);
                }
            }
            this.handleEventAppliances();
            this.handleEventMembers();
            ticks++;
        }
    }

    //TODO find a way to get events from sensors
    private void handleGlobalEvent(Event event) {
        switch (event.getEventType()) {
            case FIRE_ALARM:
                System.out.println("FACADE: Handling FIRE ALARM!");
                //chceme delat neco ve stylu:
                //house.getAlarmSystem().playSound("FIRE! EVACUATE!");
                //house.getAlarmSystem().callFirefighters();
                //house.getDoors().forEach(Door::unlock);
                //house.getLightingSystem().turnOn(100);
                //?
                house.getAllMembers().forEach(HouseHoldMember::evacuate);
                break;
            case BURGLAR_ALARM:
                System.out.println("FACADE: Handling BURGLAR ALARM!");
                //house.getAlarmSystem().callPolice();
                //house.getAlarmSystem().playSound("LoudSiren");
                house.getAllAppliances().forEach(Appliance::turnOff);
                house.getAllMembers().forEach(HouseHoldMember::hide);
                break;
            default:
                //not global event, do nothing.
                break;
        }
    }

    private void handleEventAppliances() {
        for (Appliance appliance : house.getAllAppliances()) {
            appliance.updateSimulationTick();
        }
    }

    private void handleEventMembers() {
        for (HouseHoldMember member : house.getAllMembers()) {
            member.updateSimulationTick();
        }
    }
}