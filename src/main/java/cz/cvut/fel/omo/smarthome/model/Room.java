package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Room implements InfoAboutRoom, Element {
    private int areaSquareMeters;
    private String name;
    private List<Sensor> sensors;
    private List<Appliance> appliances;
    private List<SportsEquipment> sportsEquipment;
    private List<HouseHoldMember> householdMembers;
    private House house;

    public Room(String name, int areaSquareMeters, List<Sensor> sensors,
                List<Appliance> appliances, List<SportsEquipment> sportsEquipment,
                List<HouseHoldMember> householdMembers, House house) {
        this.name = name;
        this.areaSquareMeters = areaSquareMeters;
        this.sensors = sensors;
        this.appliances = appliances;
        this.sportsEquipment = sportsEquipment;
        this.householdMembers = householdMembers;
        this.house = house;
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

    public void removeMember(HouseHoldMember member) {
        this.householdMembers.remove(member);
    }


    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
        if (householdMembers != null) {
            for (HouseHoldMember m : householdMembers) m.accept(visitor);
        }
        if (appliances != null) {
            for (Appliance a : appliances) a.accept(visitor);
        }
        if (sportsEquipment != null) {
            for (SportsEquipment s : sportsEquipment) s.accept(visitor);
        }
        if (sensors != null) {
            for (Sensor s : sensors) s.accept(visitor);
        }
    }
}
