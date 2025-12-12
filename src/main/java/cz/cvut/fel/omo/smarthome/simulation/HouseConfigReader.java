package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;
import cz.cvut.fel.omo.smarthome.model.builder.HouseBuilder;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.*;
import cz.cvut.fel.omo.smarthome.model.concreteSensors.*;
import cz.cvut.fel.omo.smarthome.model.factory.AppliancesFactory;
import cz.cvut.fel.omo.smarthome.model.factory.SportsEquipmentFactory;
import cz.cvut.fel.omo.smarthome.model.concreteSensors.SmokeSensor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Utility class responsible for reading the house configuration from a file
 * and building the {@link House} object using the {@link HouseBuilder} and factories (Factory Method pattern).
 */
public class HouseConfigReader {

    private final AppliancesFactory appFactory = new AppliancesFactory();
    private final SportsEquipmentFactory sportFactory = new SportsEquipmentFactory();

    /**
     * Loads the house structure and contents from a specified configuration file.
     *
     * @param filename The path to the configuration file (e.g., "config.txt").
     * @return The fully constructed {@link House} object.
     */
    public House loadHouse(String filename) {
        HouseBuilder builder = new HouseBuilder("Smart House", "Configured Location");
        Room currentRoom = null;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();

                String type = parts[0].toUpperCase();

                switch (type) {
                    case "ROOM" -> {
                        // ROOM, Name, Area
                        currentRoom = new Room(parts[1], Integer.parseInt(parts[2]),
                                new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), null);
                        builder = builder.addRoom(currentRoom);
                    }
                    case "MEMBER" -> {
                        if (currentRoom != null) {
                            // MEMBER, Type, Name, Age
                            HouseHoldMember member = createMember(parts[1], parts[2], Integer.parseInt(parts[3]), currentRoom);
                            builder = builder.addMember(member);
                        }
                    }
                    case "APPLIANCE" -> {
                        if (currentRoom != null) {
                            // APPLIANCE, Type, Name, Manufacturer, Model
                            Appliance app = (Appliance) appFactory.createItem(parts[1], parts[2], parts[3], parts[4], currentRoom);
                            builder = builder.addAppliance(app);
                        }
                    }
                    case "EQUIPMENT" -> {
                        if (currentRoom != null) {
                            // EQUIPMENT, Type, Name, Manufacturer, Model
                            SportsEquipment equip = sportFactory.createItem(parts[1], parts[2], parts[3], parts[4], currentRoom);
                            builder = builder.addSportsEquipment(equip);
                        }
                    }
                    case "SENSOR" -> {
                        if (currentRoom != null) {
                            // SENSOR, Type, Name, Model
                            Sensor sensor = createSensor(parts[1], parts[2], parts[3], currentRoom);
                            builder = builder.addSensor(sensor);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return builder.build();
    }

    /**
     * Factory method for creating concrete {@link HouseHoldMember} instances.
     *
     * @param type The member type string.
     * @param name The member name.
     * @param age The member age.
     * @param room The starting room.
     * @return A new {@link HouseHoldMember} instance.
     * @throws IllegalArgumentException if the member type is unknown.
     */
    private HouseHoldMember createMember(String type, String name, int age, Room room) {
        return switch (type) {
            case "Mom" -> new Mom(name, age, room);
            case "Dad" -> new Dad(name, age, room);
            case "Son" -> new Son(name, age, room);
            case "Daughter" -> new Daughter(name, age, room);
            case "Granny" -> new Granny(name, age, room);
            case "Pet" -> new Pet(name, age, room);
            default -> throw new IllegalArgumentException("Unknown member: " + type);
        };
    }

    /**
     * Factory method for creating concrete {@link Sensor} instances.
     *
     * @param type The sensor type string.
     * @param name The sensor name.
     * @param model The sensor model.
     * @param room The room location.
     * @return A new {@link Sensor} instance.
     * @throws IllegalArgumentException if the sensor type is unknown.
     */
    private Sensor createSensor(String type, String name, String model, Room room) {
        return switch (type) {
            case "SmokeSensor" -> new SmokeSensor(name, model, room);
            case "LightSensor" -> new LightSensor(name, model, room);
            case "TemperatureInsideSensor" -> new TemperatureInsideSensor(name, model, room);
            case "MoveSensor" -> new MoveSensor(name, model, room);
            case "HumiditySensor" -> new HumiditySensor(name, model, room);
            case "WindSensor" -> new WindSensor(name, model, room);
            case "TimeSensor" -> new TimeSensor(name, model, room);
            default -> throw new IllegalArgumentException("Unknown sensor: " + type);
        };
    }
}