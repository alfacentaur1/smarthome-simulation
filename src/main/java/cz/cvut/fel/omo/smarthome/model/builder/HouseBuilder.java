package cz.cvut.fel.omo.smarthome.model.builder;

import cz.cvut.fel.omo.smarthome.model.*;

import java.util.ArrayList;
import java.util.List;

public class HouseBuilder {
    private House house;

    public HouseBuilder(String name, String location) {
        this.house = new House(name, location);
    }

    public HouseBuilder addRoom(Room room) {
        this.house.addRoom(room);
        return this;
    }

    public HouseBuilder addMember(HouseHoldMember member, Room room) {
        room.addMember(member);
        return this;
    }

    public HouseBuilder addAppliance(Appliance appliance, Room room) {
        room.getAppliances().add(appliance);
        return this;
    }

    public HouseBuilder addSensor(Sensor sensor, Room room) {
        room.getSensors().add(sensor);
        return this;
    }

    public House build() {
        return this.house;
    }



}
