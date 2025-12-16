package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;
import cz.cvut.fel.omo.smarthome.simulation.Room;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

/**
 * Visitor implementation that generates a configuration report of the house structure.
 * It traverses rooms and their contents to create a hierarchical text representation.
 */
public class HouseConfigVisitor implements Report, HouseConfigVisitorInterface {

    private final StringBuilder output = new StringBuilder();

    /**
     * Initializes the visitor and starts the report header.
     */
    public HouseConfigVisitor() {
        output.append("=== HOUSE REPORT ===\n");
    }

    /**
     * Visits a room and logs its name.
     * @param room the room being visited
     */
    @Override
    public void visit(Room room) {
        output.append("\nRoom: ").append(room.getName()).append("\n");
    }

    /**
     * Visits a household member and logs their name.
     * @param member the member being visited
     */
    @Override
    public void visit(HouseHoldMember member) {
        output.append("  Member: ").append(member.getName()).append("\n");
    }

    /**
     * Visits a household item (Appliance or Equipment) and logs its details.
     * @param item the item being visited
     */
    @Override
    public void visit(HouseholdItem item) {
        if (item instanceof Appliance) {
            output.append("  Appliance: ").append(item.getName()).append("\n");
        } else {
            output.append("  Equipment: ").append(item.getName()).append("\n");
        }
    }

    /**
     * Visits a sensor and logs its name.
     * @param sensor the sensor being visited
     */
    @Override
    public void visit(Sensor sensor) {
        output.append("  Sensor: ").append(sensor.getName()).append("\n");
    }

    /**
     * Writes the collected configuration report to a file.
     */
    @Override
    public void getReport() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("house_data_report.txt"))) {
            writer.print(output.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}