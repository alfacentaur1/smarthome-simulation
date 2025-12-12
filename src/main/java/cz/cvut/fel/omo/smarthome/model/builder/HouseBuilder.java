package cz.cvut.fel.omo.smarthome.model.builder;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.simulation.House;

/**
 * Builder class for constructing {@link House} objects using the Builder design pattern.
 * This class provides a fluent interface (method chaining) and maintains contextual state
 * (the currently active room) to simplify the setup of the house structure and its contents.
 *

 [Image of the Builder design pattern diagram]

 */
public class HouseBuilder {

    /** The House object being constructed. */
    private House house;

    /** The currently active room where subsequent items (appliances, members, etc.) will be placed. */
    private Room currentRoom;

    /**
     * Constructs a new HouseBuilder, initializing the underlying {@link House} object.
     * The builder starts with no active room.
     *
     * @param name The name of the house.
     * @param location The geographical location of the house.
     */
    public HouseBuilder(String name, String location) {
        this.house = new House(name, location);
        this.currentRoom = null;
    }

    /**
     * Adds a new {@link Room} to the house and sets it as the current active room.
     * All subsequent item additions (equipment, members, etc.) will be placed in this room
     * until a new room is added or the house is built.
     *
     * @param room The room to add.
     * @return The current builder instance for method chaining.
     */
    public HouseBuilder addRoom(Room room) {
        this.house.addRoom(room);
        room.setHouse(this.house);
        this.currentRoom = room;
        return this;
    }

    /**
     * Adds {@link SportsEquipment} to the currently active room.
     *
     * @param equipment The sports equipment to add.
     * @return The current builder instance for method chaining.
     * @throws IllegalStateException if {@code addRoom()} has not been called first.
     */
    public HouseBuilder addSportsEquipment(SportsEquipment equipment) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding sports equipment.");
        }
        equipment.setRoom(this.currentRoom);
        this.currentRoom.getSportsEquipment().add(equipment);
        return this;
    }

    /**
     * Adds a {@link HouseHoldMember} to the currently active room and links them to the house.
     *
     * @param member The household member to add.
     * @return The current builder instance for method chaining.
     * @throws IllegalStateException if {@code addRoom()} has not been called first.
     */
    public HouseBuilder addMember(HouseHoldMember member) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding a member.");
        }
        member.setRoom(this.currentRoom);
        this.currentRoom.addMember(member);
        member.setHouse(this.house);
        return this;
    }

    /**
     * Adds an {@link Appliance} to the currently active room.
     *
     * @param appliance The appliance to add.
     * @return The current builder instance for method chaining.
     * @throws IllegalStateException if {@code addRoom()} has not been called first.
     */
    public HouseBuilder addAppliance(Appliance appliance) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding an appliance.");
        }
        appliance.setRoom(this.currentRoom);
        this.currentRoom.getAppliances().add(appliance);
        return this;
    }

    /**
     * Adds a {@link Sensor} to the currently active room.
     *
     * @param sensor The sensor to add.
     * @return The current builder instance for method chaining.
     * @throws IllegalStateException if {@code addRoom()} has not been called first.
     */
    public HouseBuilder addSensor(Sensor sensor) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding a sensor.");
        }
        sensor.setRoom(this.currentRoom);
        this.currentRoom.getSensors().add(sensor);
        return this;
    }

    /**
     * Finalizes the construction and returns the fully configured {@link House} object.
     *
     * @return The built House instance.
     */
    public House build() {
        return this.house;
    }
}