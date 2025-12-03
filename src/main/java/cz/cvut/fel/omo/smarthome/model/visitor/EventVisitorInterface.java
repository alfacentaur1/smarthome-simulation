package cz.cvut.fel.omo.smarthome.model.visitor;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;

public interface EventVisitorInterface {
    void visit(HouseHoldMember member);
    void visit(HouseholdItem item);
}