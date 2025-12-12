package cz.cvut.fel.omo.smarthome.model.visitor;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;

/**
 * Interface defining the contract for a Visitor specialized in tracking power consumption.
 * Part of the Visitor design pattern.
 */
public interface ConsumptionVisitorInterface {
    /**
     * Defines the action to be performed when visiting an appliance.
     *
     * @param appliance The {@link Appliance} element.
     */
    void visit(Appliance appliance);
}