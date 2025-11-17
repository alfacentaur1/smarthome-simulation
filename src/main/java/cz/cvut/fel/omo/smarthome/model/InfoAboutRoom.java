package cz.cvut.fel.omo.smarthome.model;

import java.util.List;

public interface InfoAboutRoom {
    List<HouseHoldMember> getMembers();
    List<SportsEquipment> getEquipments();
    List<Appliance> getAppliances();
    List<Sensor> getSensors();


}
