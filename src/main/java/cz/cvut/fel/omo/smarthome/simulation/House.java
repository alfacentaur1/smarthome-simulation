package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;
import cz.cvut.fel.omo.smarthome.model.visitor.Report;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class House {
    private String name;
    private String location;
    private List<Room> rooms = new ArrayList<>();

    public House(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public List<Sensor> getAllSensors() {
        List<Sensor> sensors = new ArrayList<>();
        for (Room room : rooms) {
            sensors.addAll(room.getSensors());
        }
        return sensors;
    }

    public List<HouseHoldMember> getAllMembers() {
        List<HouseHoldMember> members = new ArrayList<>();
        for (Room room : rooms) {
            members.addAll(room.getMembers());
        }
        return members;
    }

    public List<Appliance> getAllAppliances() {
        List<Appliance> appliances = new ArrayList<>();
        for (Room room : rooms) {
            appliances.addAll(room.getAppliances());
        }
        return appliances;
    }

    public List<SportsEquipment> getAllSportsEquipment() {
        List<SportsEquipment> sportsEquipments = new ArrayList<>();
        for (Room room : rooms) {
            sportsEquipments.addAll(room.getSportsEquipment());
        }
        return sportsEquipments;
    }

    public void collectData(Report visitor) {
        for(Room room : rooms) {
            room.accept(visitor);
        }
    }

    public Optional<Room> getRoom(String name) {
        for (Room room : rooms) {
            if (room.getName().equalsIgnoreCase(name)) {
                return Optional.of(room);
            }
        }
        return Optional.empty();
    }

    /**
     * Calculates total consumption from all appliances in the house.
     * This aggregates the totalEnergyConsumed tracked by individual appliances.
     */
    public double calculateTotalConsumption() {
        double total = 0;
        for(Appliance appliance : getAllAppliances()){
            total += appliance.getTotalEnergyConsumed();
        }
        return total;
    }

    public List<HouseholdItem> getAllHouseholdItems() {
        List<HouseholdItem> items = new ArrayList<>();
        for (Room room : rooms) {
            items.addAll(room.getAppliances());
            items.addAll(room.getEquipments());
        }
        return items;
    }

    public void addRoom(Room room) {
        this.rooms.add(room);
    }

    public void generateReport(Report visitor) {
        collectData(visitor);
        visitor.getReport();
    }
}