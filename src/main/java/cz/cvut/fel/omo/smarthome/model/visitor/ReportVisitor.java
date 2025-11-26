package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;

public interface ReportVisitor {

    default void visit(Room room){};
    default void visit(HouseHoldMember member){};
    default void visit(HouseholdItem item){};
    default void visit(Sensor sensor){};

    void getReport();
}