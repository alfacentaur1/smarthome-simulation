package cz.cvut.fel.omo.smarthome.model.builder;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.simulation.House;

/**
 * Builder class for constructing House objects with a fluent interface(method chaining) - builder with context
 */
public class HouseBuilder {
    private House house;
    private Room currentRoom;

    public HouseBuilder(String name, String location) {
        this.house = new House(name, location);
        this.currentRoom = null;
    }

    public HouseBuilder addRoom(Room room) {
        this.house.addRoom(room);
        this.currentRoom = room;
        return this;
    }

    public HouseBuilder addMember(HouseHoldMember member) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding a member.");
        }
        this.currentRoom.addMember(member);
        return this;
    }

    public HouseBuilder addAppliance(Appliance appliance) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding an appliance.");
        }
        this.currentRoom.getAppliances().add(appliance);
        return this;
    }

    public HouseBuilder addSensor(Sensor sensor) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding a sensor.");
        }
        this.currentRoom.getSensors().add(sensor);
        return this;
    }

    public House build() {
        return this.house;
    }
}


