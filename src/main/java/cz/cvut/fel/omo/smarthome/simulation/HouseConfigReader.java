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

public class HouseConfigReader {

    private final AppliancesFactory appFactory = new AppliancesFactory();
    private final SportsEquipmentFactory sportFactory = new SportsEquipmentFactory();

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
                        currentRoom = new Room(parts[1], Integer.parseInt(parts[2]),
                                new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), null);
                        builder = builder.addRoom(currentRoom);
                    }
                    case "MEMBER" -> {
                        if (currentRoom != null) {
                            HouseHoldMember member = createMember(parts[1], parts[2], Integer.parseInt(parts[3]), currentRoom);
                            builder = builder.addMember(member);
                        }
                    }
                    case "APPLIANCE" -> {
                        if (currentRoom != null) {
                            Appliance app = (Appliance) appFactory.createItem(parts[1], parts[2], parts[3], parts[4], currentRoom);
                            builder = builder.addAppliance(app);
                        }
                    }
                    case "EQUIPMENT" -> {
                        if (currentRoom != null) {
                            SportsEquipment equip = sportFactory.createItem(parts[1], parts[2], parts[3], parts[4], currentRoom);
                            builder = builder.addSportsEquipment(equip);
                        }
                    }
                    case "SENSOR" -> {
                        if (currentRoom != null) {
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