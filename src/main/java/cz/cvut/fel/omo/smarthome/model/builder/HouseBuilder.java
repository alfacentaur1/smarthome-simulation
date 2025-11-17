package cz.cvut.fel.omo.smarthome.model.builder;

import cz.cvut.fel.omo.smarthome.model.*;

import java.util.ArrayList;
import java.util.List;

public class HouseBuilder {
    private House house;

    public HouseBuilder(String name) {
        this.house = new House(name);
    }

    public HouseBuilder addRoom(Room room) {
        this.house.addRoom(room);
        return this;
    }

    public HouseBuilder addMember(HouseHoldMember member) {
        this.house.addMember(member);
        return this;
    }

    public HouseBuilder addAppliance(Appliance appliance) {
        this.house.addAppliance(appliance);
        return this;
    }

    public HouseBuilder addSensor(Sensor sensor) {
        this.house.addSensor(sensor);
        return this;
    }

    public House build() {
        return this.house;
    }



}
