package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import java.util.List;

/**
 * Interface defining methods to retrieve information about the contents of a room
 * within the smart home context. It provides an API to access the entities
 * currently located in that specific location.
 */
public interface InfoAboutRoom {

    /**
     * Returns a list of all household members (HouseHoldMember) currently
     * present in the room.
     *
     * @return An unmodifiable list of household members.
     */
    List<HouseHoldMember> getMembers();

    /**
     * Returns a list of all sports equipment (SportsEquipment)
     * located in the room.
     *
     * @return An unmodifiable list of sports equipment.
     */
    List<SportsEquipment> getEquipments();

    /**
     * Returns a list of all appliances (Appliance) placed in the room.
     *
     * @return An unmodifiable list of appliances.
     */
    List<Appliance> getAppliances();

    /**
     * Returns a list of all sensors (Sensor) installed in the room.
     *
     * @return An unmodifiable list of sensors.
     */
    List<Sensor> getSensors();
}