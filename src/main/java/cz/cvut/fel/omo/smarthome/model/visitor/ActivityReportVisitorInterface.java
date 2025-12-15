package cz.cvut.fel.omo.smarthome.model.visitor;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;

/**
 * Interface defining the contract for a Visitor specialized in reporting member activity.
 * Part of the Visitor design pattern.
 */
public interface ActivityReportVisitorInterface {
    /**
     * Defines the action to be performed when visiting a household member.
     *
     * @param member The {@link HouseHoldMember} element.
     */
    void visit(HouseHoldMember member);
}