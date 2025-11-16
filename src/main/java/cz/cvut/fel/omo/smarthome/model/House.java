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
    private static House instance;
    private String name;
    private List<Room> rooms = new ArrayList<>();
    private List<HouseHoldMember> members = new ArrayList<>();
    private List<Appliance> appliances = new ArrayList<>();
    private List<Sensor> sensors = new ArrayList<>();

    //strategy
    @Setter
    @Getter
    private ElectricityPricingStrategy pricingStrategy;

    public House(String name) {
    }


    public void addRoom(Room room) { this.rooms.add(room); }
    public void addMember(HouseHoldMember member) { this.members.add(member); }
    public void addAppliance(Appliance appliance) { this.appliances.add(appliance); }
    public void addSensor(Sensor sensor) { this.sensors.add(sensor); }
    public List<HouseHoldMember> getMembers() { return members; }
    public List<Appliance> getAppliances() { return appliances; }
    public List<Sensor> getSensors() { return sensors; }

    /**
     * Collect data for report using Visitor pattern
     **/
    public void collectData(ReportVisitor visitor) {
        for(HouseHoldMember member : members){
            member.accept(visitor);
        }
        for(Appliance appliance : appliances){
            appliance.accept(visitor);
        }
    }

    public Optional<Room> getGarden() {
        for (Room room : rooms) {
            if (room.getName().equals("Garden")) {
                return Optional.of(room);
            }
        }
        return Optional.empty();

    }

public double calculateTotalConsumptionCost() {
    double totalConsumption = appliances.stream()
            .mapToDouble(Appliance::getTotalEnergyConsumed)
            .sum();

    if (pricingStrategy != null) {
        return totalConsumption * pricingStrategy.calculateElectricityPrice();
    }

    //default is 0 if no pricing strategy
    return 0;
}
}

