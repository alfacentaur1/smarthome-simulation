package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.exception.HouseConfigurationException;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;
import cz.cvut.fel.omo.smarthome.model.builder.HouseBuilder;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.*;
import cz.cvut.fel.omo.smarthome.model.concreteSensors.*;
import cz.cvut.fel.omo.smarthome.model.factory.AppliancesFactory;
import cz.cvut.fel.omo.smarthome.model.factory.SportsEquipmentFactory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import lombok.extern.java.Log;

/**
 * Utility class responsible for reading the house configuration from a file
 * and building the {@link House} object using the {@link HouseBuilder} and factories (Factory Method pattern).
 */
@Log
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
        HouseBuilder builder = new HouseBuilder("My Smart Home", "1234 Elm Street");
        Room currentRoom = null;
        int lineNumber = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                // Ignore empty lines or comments
                if (line.trim().isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split(",");
                // Trim all parts
                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].trim();
                }

                if (parts.length == 0 || parts[0].isEmpty()) continue;

                String type = parts[0].toUpperCase();

                try {
                    switch (type) {
                        case "ROOM" -> {
                            // Expected: ROOM, Name, Area (3 parts)
                            validateLength(parts, 3, lineNumber, "ROOM");
                            String roomName = parts[1];
                            int area = parseIntSafe(parts[2], lineNumber);

                            currentRoom = new Room(roomName, area,
                                    new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), null);
                            builder = builder.addRoom(currentRoom);
                        }
                        case "MEMBER" -> {
                            ensureRoomExists(currentRoom, lineNumber);
                            // Expected: MEMBER, Type, Name, Age (4 parts)
                            validateLength(parts, 4, lineNumber, "MEMBER");

                            HouseHoldMember member = createMember(parts[1], parts[2], parseIntSafe(parts[3], lineNumber), currentRoom);
                            builder = builder.addMember(member);
                        }
                        case "APPLIANCE" -> {
                            ensureRoomExists(currentRoom, lineNumber);
                            // Expected: APPLIANCE, Type, Name, Manufacturer, Model (5 parts)
                            validateLength(parts, 5, lineNumber, "APPLIANCE");

                            Appliance app = (Appliance) appFactory.createItem(parts[1], parts[2], parts[3], parts[4], currentRoom);
                            builder = builder.addAppliance(app);
                        }
                        case "EQUIPMENT" -> {
                            ensureRoomExists(currentRoom, lineNumber);
                            // Expected: EQUIPMENT, Type, Name, Manufacturer, Model (5 parts)
                            validateLength(parts, 5, lineNumber, "EQUIPMENT");

                            SportsEquipment equip = sportFactory.createItem(parts[1], parts[2], parts[3], parts[4], currentRoom);
                            builder = builder.addSportsEquipment(equip);
                        }
                        case "SENSOR" -> {
                            ensureRoomExists(currentRoom, lineNumber);
                            // Expected: SENSOR, Type, Name, Model (4 parts)
                            validateLength(parts, 4, lineNumber, "SENSOR");

                            Sensor sensor = createSensor(parts[1], parts[2], parts[3], currentRoom);
                            builder = builder.addSensor(sensor);
                        }
                        default -> log.warning("Line " + lineNumber + ": Unknown entity type '" + type + "'. Skipping.");
                    }
                } catch (IllegalArgumentException e) {
                    log.severe("Line " + lineNumber + ": Configuration error - " + e.getMessage());
                    throw new HouseConfigurationException("Error on line " + lineNumber + ": " + e.getMessage(), e);
                }
            }
        } catch (IOException e) {
            throw new HouseConfigurationException("Failed to read configuration file: " + filename, e);
        }

        return builder.build();
    }

    /**
     * Validates that the line has at least the expected number of parameters.
     */
    private void validateLength(String[] parts, int expected, int lineNum, String type) {
        if (parts.length < expected) {
            throw new HouseConfigurationException(
                    String.format("Line %d: Invalid format for %s. Expected at least %d values, got %d. Content: %s",
                            lineNum, type, expected, parts.length, String.join(", ", parts))
            );
        }
    }

    /**
     * Safely parses an integer from a string, throwing a descriptive exception on failure.
     */
    private int parseIntSafe(String value, int lineNum) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new HouseConfigurationException("Line " + lineNum + ": Expected a number, but got '" + value + "'");
        }
    }

    /**
     * Ensures that a room has been defined before adding items to it.
     */
    private void ensureRoomExists(Room room, int lineNum) {
        if (room == null) {
            throw new HouseConfigurationException("Line " + lineNum + ": Attempted to define an item outside of a defined ROOM.");
        }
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
            default -> throw new IllegalArgumentException("Unknown member type: " + type);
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
            default -> throw new IllegalArgumentException("Unknown sensor type: " + type);
        };
    }
}