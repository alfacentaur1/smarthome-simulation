package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.*;

public interface ReportVisitor {
    void visit(Room room);
    void visit(HouseHoldMember member);
    void visit(HouseholdItem item);
    void visit(Sensor sensor);

    void getReport();
}