package cz.cvut.fel.omo.smarthome.model;

import java.util.List;

public class Room implements InfoAboutRoom{
    private boolean isOutdoor;
    private int areaSquareMeters;
    private String name;
    private List<Sensor> sensors;
    private List<Appliance> appliances;
    private List<SportsEquipment> sportsEquipment;
    private List<HouseHoldMember> householdMembers;

    public Room(String name, boolean isOutdoor, int areaSquareMeters, List<Sensor> sensors,
                List<Appliance> appliances, List<SportsEquipment> sportsEquipment,
                List<HouseHoldMember> householdMembers) {
        this.name = name;
        this.isOutdoor = isOutdoor;
        this.areaSquareMeters = areaSquareMeters;
        this.sensors = sensors;
        this.appliances = appliances;
        this.sportsEquipment = sportsEquipment;
        this.householdMembers = householdMembers;
    }



    @Override
    public List<HouseHoldMember> getMembers() {
        return householdMembers;
    }

    @Override
    public List<SportsEquipment> getEquipments() {
        return sportsEquipment;
    }

    @Override
    public List<Appliance> getAppliances() {
        return appliances;
    }

    @Override
    public List<Sensor> getSensors() {
        return sensors;
    }

    public void addMember(HouseHoldMember member) {
        this.householdMembers.add(member);
    }

    public String getName() {
        return name;
    }

    public void removeMember(HouseHoldMember member) {
        this.householdMembers.remove(member);
    }

    public boolean isOutdoor() {
        return isOutdoor;
    }

    public int getAreaSquareMeters() {
        return areaSquareMeters;
    }


}
