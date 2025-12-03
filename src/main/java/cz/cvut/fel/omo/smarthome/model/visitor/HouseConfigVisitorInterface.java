package cz.cvut.fel.omo.smarthome.model.visitor;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public interface HouseConfigVisitorInterface {
    void visit(Room room);
    void visit(HouseHoldMember member);
    void visit(HouseholdItem item);
    void visit(Sensor sensor);
}