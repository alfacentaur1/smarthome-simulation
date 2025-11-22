package cz.cvut.fel.omo.smarthome.model.visitor;
import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.*;
import java.util.HashMap;
import java.util.Map;

public class ConsumptionVisitor implements ReportVisitor{
    private Map<String, Integer> consumptionByAppliance = new HashMap<>();
    private int totalElectricity = 0;

    public ConsumptionVisitor() {}
    // Members do not contribute to electricity consumption
    @Override public void visit(Mom mom) {}
    @Override public void visit(Dad dad) {}
    @Override public void visit(Son son) {}
    @Override public void visit(Daughter daughter) {}
    @Override public void visit(Granny granny) {}
    @Override public void visit(Pet pet) {}



    private void collectConsumption(Appliance appliance) {

        int consumption = appliance.getTotalEnergyConsumed();
        consumptionByAppliance.put(appliance.getName(), consumption);
        this.totalElectricity += consumption;
    }
    @Override
    public void visit(Room room) {
    }

    @Override public void visit(HeatingSystem heater) { collectConsumption(heater); }
    @Override public void visit(Fridge fridge) { collectConsumption(fridge); }
    @Override public void visit(WateringSystem watering) { collectConsumption(watering); }
    @Override public void visit(AlarmSystem alarm) { collectConsumption(alarm); }
    @Override public void visit(Blinds blinds) { collectConsumption(blinds); }
    @Override public void visit(CoffeeMachine coffee) { collectConsumption(coffee); }
    @Override public void visit(Door door) { collectConsumption(door); }
    @Override public void visit(LightningSystem lights) { collectConsumption(lights); }
    @Override public void visit(PetFeeder feeder) { collectConsumption(feeder); }
    @Override public void visit(Ventilation ventilation) { collectConsumption(ventilation); }

    @Override
    public void getReport() {
        System.out.println("--- Consumption Report (Electricity) ---");

        consumptionByAppliance.forEach((name, data) -> {
            System.out.println("Appliance: " + name + " -> " + data + " Wh");
        });

        System.out.println("-------------------------------------------");
        System.out.println("TOTAL ELECTRICITY: " + totalElectricity + " Wh");
        System.out.println("-------------------------------------------");
    }
}
