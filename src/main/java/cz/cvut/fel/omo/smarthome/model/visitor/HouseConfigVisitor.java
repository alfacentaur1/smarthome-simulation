package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;
import cz.cvut.fel.omo.smarthome.simulation.Room;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class HouseConfigVisitor implements Report {

    private StringBuilder output = new StringBuilder();

    public HouseConfigVisitor() {
        output.append("=== HOUSE REPORT ===\n");
    }

    public void visit(Room room) {
        output.append("\nRoom: ").append(room.getName()).append("\n");
    }

    public void visit(HouseHoldMember member) {
        output.append("  Member: ").append(member.getName()).append("\n");
    }

    public void visit(HouseholdItem item) {
        if (item instanceof Appliance) {
            output.append("  Appliance: ").append(item.getName()).append("\n");
        } else {
            output.append("  Equipment: ").append(item.getName()).append("\n");
        }
    }
    public void visit(Sensor sensor) {
        output.append("  Sensor: ").append(sensor.getName()).append("\n");
    }

    @Override
    public void getReport() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("house_data_report.txt"))) {
            writer.print(output.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}