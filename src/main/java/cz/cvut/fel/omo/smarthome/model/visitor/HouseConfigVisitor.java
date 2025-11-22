package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.*;
import cz.cvut.fel.omo.smarthome.model.concreteMembers.*;
import cz.cvut.fel.omo.smarthome.model.concreteSensors.*;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class HouseConfigVisitor implements ReportVisitor{
    public HouseConfigVisitor() {
        System.out.println("========== HOUSE CONFIGURATION REPORT ==========");
    }


    @Override
    public void visit(Room room) {
        System.out.println("------------------------------------------------");
        System.out.println("ROOM: " + room.getName());
        printList("Members", room.getMembers());
        printList("Appliances", room.getAppliances());
        printList("Sensors", room.getSensors());
        printList("Sports Equipment", room.getEquipments());
    }

    private void printList(String title, List<?> items) {
        if (items != null && !items.isEmpty()) {
            System.out.println("  [" + title + "]:");
            for (Object item : items) {
                String name = "";
                if (item instanceof HouseholdItem) name = ((HouseholdItem) item).getName();
                else if (item instanceof HouseHoldMember) name = ((HouseHoldMember) item).getName();
                else if (item instanceof Sensor) name = ((Sensor) item).getName();

                System.out.println("    - " + name + " (" + item.getClass().getSimpleName() + ")");
            }
        }
    }


    @Override public void visit(Mom mom) {}
    @Override public void visit(Dad dad) {}
    @Override public void visit(Son son) {}
    @Override public void visit(Daughter daughter) {}
    @Override public void visit(Granny granny) {}
    @Override public void visit(Pet pet) {}

    @Override public void visit(AlarmSystem alarm) {}
    @Override public void visit(Blinds blinds) {}
    @Override public void visit(CoffeeMachine coffee) {}
    @Override public void visit(Door door) {}
    @Override public void visit(Fridge fridge) {}
    @Override public void visit(HeatingSystem heater) {}
    @Override public void visit(LightningSystem lights) {}
    @Override public void visit(PetFeeder feeder) {}
    @Override public void visit(Ventilation ventilation) {}
    @Override public void visit(WateringSystem watering) {}

    @Override
    public void getReport() {
        System.out.println("================================================");
    }
}


