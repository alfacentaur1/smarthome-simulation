package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;
import cz.cvut.fel.omo.smarthome.model.visitor.*;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents the entire smart house structure.
 * It acts as the root {@link Element} for the Visitor pattern, containing and propagating
 * visitors to all rooms and their contents.
 */
public class House implements Element {
    private String name;
    private String location;
    /**
     * -- GETTER --
     *  Returns the list of all rooms in the house.
     *
     * @return List of Room objects.
     */
    @Getter
    private List<Room> rooms = new ArrayList<>();

    /**
     * Constructs a new House.
     *
     * @param name Name of the house
     * @param location Location of the house
     */
    public House(String name, String location) {
        this.name = name;
        this.location = location;
    }

    /**
     * Gathers all {@link Sensor} objects from all rooms in the house.
     *
     * @return A list of all sensors.
     */
    public List<Sensor> getAllSensors() {
        List<Sensor> sensors = new ArrayList<>();
        for (Room room : rooms) {
            sensors.addAll(room.getSensors());
        }
        return sensors;
    }

    /**
     * Gathers all {@link HouseHoldMember} objects from all rooms in the house.
     *
     * @return A list of all members.
     */
    public List<HouseHoldMember> getAllMembers() {
        List<HouseHoldMember> members = new ArrayList<>();
        for (Room room : rooms) {
            members.addAll(room.getMembers());
        }
        return members;
    }

    /**
     * Gathers all {@link Appliance} objects from all rooms in the house.
     *
     * @return A list of all appliances.
     */
    public List<Appliance> getAllAppliances() {
        List<Appliance> appliances = new ArrayList<>();
        for (Room room : rooms) {
            appliances.addAll(room.getAppliances());
        }
        return appliances;
    }

    /**
     * Gathers all {@link SportsEquipment} objects from all rooms in the house.
     *
     * @return A list of all sports equipment.
     */
    public List<SportsEquipment> getAllSportsEquipment() {
        List<SportsEquipment> sportsEquipments = new ArrayList<>();
        for (Room room : rooms) {
            sportsEquipments.addAll(room.getSportsEquipment());
        }
        return sportsEquipments;
    }

    // --- Visitor Methods Implementation ---

    /**
     * Accepts a visitor for generating house configuration.
     * Propagates the visitor to all rooms.
     *
     * @param visitor the configuration visitor
     */
    @Override
    public void accept(HouseConfigVisitorInterface visitor) {
        for (Room room : rooms) {
            room.accept(visitor);
        }
    }

    /**
     * Accepts a visitor for calculating power consumption.
     * Propagates the visitor to all rooms.
     *
     * @param visitor the consumption visitor
     */
    @Override
    public void accept(ConsumptionVisitorInterface visitor) {
        for (Room room : rooms) {
            room.accept(visitor);
        }
    }

    /**
     * Accepts a visitor for event reporting.
     * Propagates the visitor to all rooms.
     *
     * @param visitor the event visitor
     */
    @Override
    public void accept(EventVisitorInterface visitor) {
        for (Room room : rooms) {
            room.accept(visitor);
        }
    }

    /**
     * Accepts a visitor for activity reporting.
     * Propagates the visitor to all rooms.
     *
     * @param visitor the activity report visitor
     */
    @Override
    public void accept(ActivityReportVisitorInterface visitor) {
        for (Room room : rooms) {
            room.accept(visitor);
        }
    }

    /**
     * Retrieves a room by its name (case-insensitive search).
     *
     * @param name The name of the room to find.
     * @return An {@link Optional} containing the room if found, or empty otherwise.
     */
    public Optional<Room> getRoom(String name) {
        for (Room room : rooms) {
            if (room.getName().equalsIgnoreCase(name)) {
                return Optional.of(room);
            }
        }
        return Optional.empty();
    }


    /**
     * Gathers all {@link HouseholdItem} objects (Appliances and Sports Equipment) from all rooms.
     *
     * @return A list of all household items.
     */
    public List<HouseholdItem> getAllHouseholdItems() {
        List<HouseholdItem> items = new ArrayList<>();
        for (Room room : rooms) {
            items.addAll(room.getAppliances());
            items.addAll(room.getEquipments());
        }
        return items;
    }

    /**
     * Adds a new room to the house structure.
     *
     * @param room The room to add.
     */
    public void addRoom(Room room) {
        this.rooms.add(room);
    }

}