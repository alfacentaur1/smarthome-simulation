package cz.cvut.fel.omo.smarthome.model;

import java.util.List;

public class Room {
    private boolean isOutdoor;
    private int areaSquareMeters;
    private String name;
    private List<Sensor> sensors;
    private List<Appliance> appliances;
    private List<SportsEquipment> sportsEquipment;
    private List<HouseholdMember> householdMembers;
}
