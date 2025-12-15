package cz.cvut.fel.omo.smarthome.simulation;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.*;
import cz.cvut.fel.omo.smarthome.model.visitor.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Represents a room in the house.
 * Acts as a container for members, items, and sensors, and propagates visitors to them.
 * Implements {@link InfoAboutRoom} to expose contents and {@link Element} for the Visitor pattern.
 */
@Getter
@Setter
public class Room implements InfoAboutRoom, Element {
    private int areaSquareMeters;
    private String name;
    private List<Sensor> sensors;
    private List<Appliance> appliances;
    private List<SportsEquipment> sportsEquipment;
    private List<HouseHoldMember> householdMembers;
    private House house;

    /**
     * Constructs a new Room.
     *
     * @param name The name of the room.
     * @param areaSquareMeters The size of the room in square meters.
     * @param sensors List of sensors in the room.
     * @param appliances List of appliances in the room.
     * @param sportsEquipment List of sports equipment in the room.
     * @param householdMembers List of members currently in the room.
     * @param house The parent {@link House} object.
     */
    public Room(String name, int areaSquareMeters, List<Sensor> sensors,
                List<Appliance> appliances, List<SportsEquipment> sportsEquipment,
                List<HouseHoldMember> householdMembers, House house) {
        this.name = name;
        this.areaSquareMeters = areaSquareMeters;
        this.sensors = sensors;
        this.appliances = appliances;
        this.sportsEquipment = sportsEquipment;
        this.householdMembers = householdMembers;
        this.house = house;
    }

    /**
     * Gets the list of household members in the room.
     *
     * @return List of members.
     */
    @Override
    public List<HouseHoldMember> getMembers() {
        return householdMembers;
    }

    /**
     * Gets the list of sports equipment in the room.
     *
     * @return List of equipment.
     */
    @Override
    public List<SportsEquipment> getEquipments() {
        return sportsEquipment;
    }

    /**
     * Gets the list of appliances in the room.
     *
     * @return List of appliances.
     */
    @Override
    public List<Appliance> getAppliances() {
        return appliances;
    }

    /**
     * Gets the list of sensors in the room.
     *
     * @return List of sensors.
     */
    @Override
    public List<Sensor> getSensors() {
        return sensors;
    }

    /**
     * Adds a member to the room.
     *
     * @param member The member to add.
     */
    public void addMember(HouseHoldMember member) {
        this.householdMembers.add(member);
    }

    /**
     * Removes a member from the room.
     *
     * @param member The member to remove.
     */
    public void removeMember(HouseHoldMember member) {
        this.householdMembers.remove(member);
    }

    // --- Visitor Propagation ---

    /**
     * Accepts the configuration visitor and propagates it to all elements in the room.
     *
     * @param visitor the configuration visitor.
     */
    @Override
    public void accept(HouseConfigVisitorInterface visitor) {
        // Visit the room itself
        visitor.visit(this);

        // Propagate to all contents
        if (householdMembers != null) householdMembers.forEach(m -> m.accept(visitor));
        if (appliances != null) appliances.forEach(a -> a.accept(visitor));
        if (sportsEquipment != null) sportsEquipment.forEach(s -> s.accept(visitor));
        if (sensors != null) sensors.forEach(s -> s.accept(visitor));
    }

    /**
     * Accepts the consumption visitor and propagates it only to appliances (potential consumers).
     *
     * @param visitor the consumption visitor.
     */
    @Override
    public void accept(ConsumptionVisitorInterface visitor) {
        // Propagate only to potential consumers (Appliances)
        if (appliances != null) appliances.forEach(a -> a.accept(visitor));
    }

    /**
     * Accepts the event visitor and propagates it to entities that handle events.
     *
     * @param visitor the event visitor.
     */
    @Override
    public void accept(EventVisitorInterface visitor) {
        // Propagate to entities that handle events
        if (householdMembers != null) householdMembers.forEach(m -> m.accept(visitor));
        if (appliances != null) appliances.forEach(a -> a.accept(visitor));
        if (sportsEquipment != null) sportsEquipment.forEach(s -> s.accept(visitor));
    }

    /**
     * Accepts the activity report visitor and propagates it only to members.
     *
     * @param visitor the activity report visitor.
     */
    @Override
    public void accept(ActivityReportVisitorInterface visitor) {
        // Propagate only to members
        if (householdMembers != null) householdMembers.forEach(m -> m.accept(visitor));
    }
}