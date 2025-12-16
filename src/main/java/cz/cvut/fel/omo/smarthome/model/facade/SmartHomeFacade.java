package cz.cvut.fel.omo.smarthome.model.facade;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.AlarmSystem;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.model.eventLogic.EventType;
import cz.cvut.fel.omo.smarthome.simulation.House;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.java.Log;

import java.util.Optional;
import java.util.Random;

/**
 * Facade pattern implementation that simplifies the interaction with the complex smart home system.
 * It manages the simulation loop, event generation, and coordination between sensors, members, and appliances.
 */
@NoArgsConstructor
@Log
@Setter
@Getter
public class SmartHomeFacade {
    private House house;
    private int ticks;


    /**
     * Constructs the facade, setting up the house and initial observers.
     *
     * @param house The main house structure.
     */
    public SmartHomeFacade(House house) {
        this.house = house;
        this.ticks = 0;
        attachObservers();
    }

    /**
     * Runs the main simulation loop for a specified number of ticks.
     * The loop randomly triggers sensor events, member actions, or rare global emergency events.
     * We don't want to overwhelm the simulation with too many events at once - there is a logical gap of 20%
     *
     * @param maxTicks The maximum number of simulation steps to execute.
     */
    public void run(int maxTicks) {
        Random rand = new Random();
        while (ticks < maxTicks) {
            System.out.println("--- Tick " + ticks + " ---");
            double random = rand.nextDouble();
            if (random < 0.2) {
                for (Sensor sensor : house.getAllSensors()) {
                    log.info("Sensor " + sensor.getName() + " generating event.");
                    sensor.generateEvent();
                }
            } else if(random <0.7) {
                for (HouseHoldMember member : house.getAllMembers()) {
                    log.info("Member " + member.getName() + " generating event.");
                    member.generateEvent();
                }
            }
            else if(random>0.9999 ) {
                int eventId = rand.nextInt(2);
                generateGlobalEvent(eventId);
            }
            this.handleEventAppliances();
            this.handleEventMembers();
            this.resetApplianceUsedTick();
            this.resetSportsEquipment();
            ticks++;
        }
    }


    /**
     * Processes pending tasks/events for all appliances in the house.
     */
    private void handleEventAppliances() {
        for (Appliance appliance : house.getAllAppliances()) {
            appliance.updateSimulationTick();
        }
    }

    /**
     * Processes pending tasks/events for all members in the house.
     */
    private void handleEventMembers() {
        for (HouseHoldMember member : house.getAllMembers()) {
            member.updateSimulationTick();
        }
    }

    /**
     * Finds the designated "Garden" room for global events, falling back to "Living Room" if needed.
     *
     * @return The target room, or null if neither is found.
     */
    private Room findGardenRoom() {
        return house.getRoom("Garden")
                .orElseGet(() -> house.getRoom("Living Room")
                        .orElse(null));
    }

    /**
     * Generates and broadcasts a critical global event (Burglar or Fire Alarm).
     *
     * @param id The ID determining the type of global event (0 for Burglar, 1 for Fire).
     */
    private void generateGlobalEvent(int id) {
        Room targetRoom = findGardenRoom();

        if (targetRoom == null && !house.getAllSensors().isEmpty()) {
            targetRoom = house.getAllSensors().getFirst().getRoom();
        }

        // Fallback to a RANDOM room if the specific ones are missing
        if (targetRoom == null && !house.getRooms().isEmpty()) {
            Random rand = new Random();
            targetRoom = house.getRooms().get(rand.nextInt(house.getRooms().size()));
        }

        // If targetRoom is still null (e.g., empty house), don't generate global event to prevent crash.
        if (targetRoom == null) {
            log.warning("Skipping Global Event: No valid room found to target.");
            return;
        }

        switch (id) {
            case 0 -> {
                log.info("!!! GLOBAL EVENT: BURGLAR DETECTED !!!");
                Event event = new Event(
                        "BURGLAR_ENTRY",
                        targetRoom,
                        100,
                        EventType.BURGLAR_ALARM,
                        Optional.empty()
                );
                broadcastEvent(event);
            }
            case 1 -> {
                log.info("!!! GLOBAL EVENT: FIRE DETECTED !!!");
                Event event = new Event(
                        "HOUSE_FIRE",
                        targetRoom,
                        100,
                        EventType.FIRE_ALARM,
                        Optional.empty()
                );
                broadcastEvent(event);
            }
            default -> {
                log.info("Bad global event id");
            }
        }
    }

    /**
     * Broadcasts a critical event to all relevant observers: AlarmSystems, all HouseholdMembers, and all Sensors.
     *
     * @param event The critical {@link Event} to broadcast.
     */
    private void broadcastEvent(Event event) {
        house.getAllAppliances().stream()
                .filter(a -> a instanceof AlarmSystem)
                .forEach(alarm -> (alarm).update(event));

        for (HouseHoldMember member : house.getAllMembers()) {
            member.update(event);
        }

        for (Sensor sensor : house.getAllSensors()) {
            sensor.notifyObservers(event);
        }
    }

    /**
     * Attaches all household members and local room appliances to the relevant sensors as observers.
     */
    private void attachObservers() {
        for (Sensor sensor : house.getAllSensors()) {
            for (HouseHoldMember member : house.getAllMembers()) {
                sensor.attach(member);
            }
            Room sensorRoom = sensor.getRoom();
            if (sensorRoom != null) {
                for (Appliance appliance : sensorRoom.getAppliances()) {
                    sensor.attach(appliance);
                }
            }
        }
    }

    /**
     * Resets the {@code wasUsedThisTick} flag for all appliances for the next simulation step.
     */
    private void resetApplianceUsedTick() {
        for (Appliance appliance: house.getAllAppliances()) {
            appliance.resetWasUsedThisTick();
        }
    }

    /**
     * Resets the state of all sports equipment, making them available for the next tick.
     */
    public void resetSportsEquipment(){
        for (SportsEquipment sportsEquipment : house.getAllSportsEquipment()) {
            sportsEquipment.resetState();
        }
    }
}