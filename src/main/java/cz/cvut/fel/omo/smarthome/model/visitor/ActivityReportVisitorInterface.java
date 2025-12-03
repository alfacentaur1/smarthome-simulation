package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;

public interface ActivityReportVisitorInterface {
    void visit(HouseHoldMember member);
}
