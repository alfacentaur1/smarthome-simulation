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

    public House(String name) {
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

