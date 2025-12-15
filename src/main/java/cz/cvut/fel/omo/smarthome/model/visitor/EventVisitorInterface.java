package cz.cvut.fel.omo.smarthome.model.visitor;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;

/**
 * Interface defining the contract for a Visitor specialized in event reporting.
 * Part of the Visitor design pattern.
 */
public interface EventVisitorInterface {
    /**
     * Defines the action to be performed when visiting a household member.
     *
     * @param member The {@link HouseHoldMember} element.
     */
    void visit(HouseHoldMember member);

    /**
     * Defines the action to be performed when visiting a household item (Appliance or Equipment).
     *
     * @param item The {@link HouseholdItem} element.
     */
    void visit(HouseholdItem item);
}