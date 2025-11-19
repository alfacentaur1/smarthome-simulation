package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.strategy.ElectricityPricingStrategy;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.util.Optional.empty;

public class House {
    private String name;
    private String location;
    private List<Room> rooms = new ArrayList<>();

    //strategy
    @Setter
    @Getter
    private ElectricityPricingStrategy pricingStrategy;

    public House(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public List<Sensor> getAllSensors() {
        List<Sensor> sensors = new ArrayList<>();
        for (Room room : rooms) {
            sensors.addAll(room.getSensors());
        }
        return sensors;
    }

    public List<HouseHoldMember> getAllMembers() {
        List<HouseHoldMember> members = new ArrayList<>();
        for (Room room : rooms) {
            members.addAll(room.getMembers());
        }
        return members;
    }

    public List<Appliance> getAllAppliances() {
        List<Appliance> appliances = new ArrayList<>();
        for (Room room : rooms) {
            appliances.addAll(room.getAppliances());
        }
        return appliances;
    }



    /**
     * Collect data for report using Visitor pattern
     **/
    public void collectData(ReportVisitor visitor) {
        for(Room room : rooms){
            for(HouseHoldMember member : room.getMembers()){
                member.accept(visitor);
            }
            for(Appliance appliance : room.getAppliances()){
                appliance.accept(visitor);
            }
        }
    }

public double calculateTotalConsumptionCost() {
    double totalConsumption = 0;
    for(Room room : rooms){
        for(Appliance appliance : room.getAppliances()){
            totalConsumption = appliance.getTotalEnergyConsumed();
        }}

    if (pricingStrategy != null) {
        return totalConsumption * pricingStrategy.calculateElectricityPrice();
    }

    //default is 0 if no pricing strategy
    return 0;
}
    public List<HouseholdItem> getAllHouseholdItems() {
        List<HouseholdItem> items = new ArrayList<>();
        for (Room room : rooms) {
            items.addAll(room.getAppliances());
            items.addAll(room.getEquipments());
        }
        return items;
    }

    public void addRoom(Room room) {
        this.rooms.add(room);
    }
}


