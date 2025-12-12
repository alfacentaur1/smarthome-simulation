package cz.cvut.fel.omo.smarthome.model.visitor;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseHoldMember;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.HouseholdItem;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.Sensor;
import cz.cvut.fel.omo.smarthome.simulation.Room;

/**
 * Interface defining the contract for a Visitor specialized in house configuration reporting.
 * Part of the Visitor design pattern.
 */
public interface HouseConfigVisitorInterface {
    /**
     * Defines the action to be performed when visiting a room.
     *
     * @param room The {@link Room} element.
     */
    void visit(Room room);

    /**
     * Defines the action to be performed when visiting a household member.
     *
     * @param member The {@link HouseHoldMember} element.
     */
    void visit(HouseHoldMember member);

    /**
     * Defines the action to be performed when visiting a household item.
     *
     * @param item The {@link HouseholdItem} element.
     */
    void visit(HouseholdItem item);

    /**
     * Defines the action to be performed when visiting a sensor.
     *
     * @param sensor The {@link Sensor} element.
     */
    void visit(Sensor sensor);
}