package cz.cvut.fel.omo.smarthome.model;

import java.util.ArrayList;
import java.util.List;

public class House {
    private String name;
    private List<Room> rooms = new ArrayList<>();
    private List<HouseHoldMember> members = new ArrayList<>();
    private List<Appliance> appliances = new ArrayList<>();
    private List<Sensor> sensors = new ArrayList<>();

    public House(String name) {
    }
    public void addRoom(Room room) { this.rooms.add(room); }
    public void addMember(HouseHoldMember member) { this.members.add(member); }
    public void addAppliance(Appliance appliance) { this.appliances.add(appliance); }
    public void addSensor(Sensor sensor) { this.sensors.add(sensor); }
    public List<HouseHoldMember> getMembers() { return members; }
    public List<Appliance> getAppliances() { return appliances; }
    public List<Sensor> getSensors() { return sensors; }
}
