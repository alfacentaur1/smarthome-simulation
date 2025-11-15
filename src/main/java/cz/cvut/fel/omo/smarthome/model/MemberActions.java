package cz.cvut.fel.omo.smarthome.model;

public interface MemberActions {
    void generateEvent();
    public void useSportsEquipment(SportsEquipment sportsEquipment);
    public void useAppliance(Appliance appliance);
    public void repairAppliance(Appliance appliance);
    public void moveToRoom(Room room);
}
