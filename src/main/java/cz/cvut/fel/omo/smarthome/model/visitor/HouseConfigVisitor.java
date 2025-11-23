package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.*;

public class HouseConfigVisitor implements ReportVisitor {

    public HouseConfigVisitor() {
        System.out.println("========== HOUSE CONFIGURATION REPORT ==========");
    }

    @Override
    public void visit(Room room) {
        System.out.println("------------------------------------------------");
        System.out.println("ROOM: " + room.getName());
    }

    @Override
    public void visit(HouseHoldMember member) {
        System.out.println("    [Member] - " + member.getName() + " (Age: " + member.getAge() + ")");
    }

    @Override
    public void visit(HouseholdItem item) {
        String type = (item instanceof Appliance) ? "Appliance" : "Equipment";
        System.out.println("    [" + type + "] - " + item.getName() + " (" + item.getClass().getSimpleName() + ")");
    }

    @Override
    public void visit(Sensor sensor) {
        System.out.println("    [Sensor] - " + sensor.getName());
    }

    @Override
    public void getReport() {
        System.out.println("================================================");
    }
}