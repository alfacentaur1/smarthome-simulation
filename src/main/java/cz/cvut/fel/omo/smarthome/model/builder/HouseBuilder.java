package cz.cvut.fel.omo.smarthome.model.builder;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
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
        room.setHouse(this.house);
        this.currentRoom = room;
        return this;
    }

    public HouseBuilder addSportsEquipment(SportsEquipment equipment) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding sports equipment.");
        }
        equipment.setRoom(this.currentRoom);
        this.currentRoom.getSportsEquipment().add(equipment);
        return this;
    }

    public HouseBuilder addMember(HouseHoldMember member) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding a member.");
        }
        member.setRoom(this.currentRoom);
        this.currentRoom.addMember(member);
        member.setHouse(this.house);
        return this;
    }

    public HouseBuilder addAppliance(Appliance appliance) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding an appliance.");
        }
        appliance.setRoom(this.currentRoom);
        this.currentRoom.getAppliances().add(appliance);
        return this;
    }

    public HouseBuilder addSensor(Sensor sensor) {
        if (currentRoom == null) {
            throw new IllegalStateException("You must add a room (addRoom) before adding a sensor.");
        }
        sensor.setRoom(this.currentRoom);
        this.currentRoom.getSensors().add(sensor);
        return this;
    }

    public House build() {
        return this.house;
    }
}


