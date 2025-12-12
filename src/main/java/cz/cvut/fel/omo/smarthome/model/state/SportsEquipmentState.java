package cz.cvut.fel.omo.smarthome.model.state;


import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;

/**
 * Interface for the State pattern, defining the contract for all possible states of a {@link SportsEquipment}.
 */
public interface SportsEquipmentState {
    /**
     * Attempts to use the sports equipment.
     *
     * @param sportsEquipment The sports equipment context.
     * @return The resulting state.
     */
    SportsEquipmentState use(SportsEquipment sportsEquipment);

}