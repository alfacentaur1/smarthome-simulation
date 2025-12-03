package cz.cvut.fel.omo.smarthome.model.visitor;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;

public interface ConsumptionVisitorInterface {
    void visit(Appliance appliance);
}
