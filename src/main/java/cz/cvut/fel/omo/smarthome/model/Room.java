package cz.cvut.fel.omo.smarthome.model;

import java.util.List;

public class Room implements InfoAboutRoom{
    private boolean isOutdoor;
    private int areaSquareMeters;
    private String name;
    private List<Sensor> sensors;
    private List<Appliance> appliances;
    private List<SportsEquipment> sportsEquipment;
    private List<HouseHoldMemberActions> householdMembers;

    @Override
    public List<HouseHoldMemberActions> getMembers() {
        return List.of();
    }

    @Override
    public List<SportsEquipment> getEquipments() {
        return List.of();
    }

    @Override
    public List<Appliance> getAppliances() {
        return List.of();
    }
}
