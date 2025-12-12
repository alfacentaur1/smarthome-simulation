package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import lombok.extern.java.Log;

/**
 * Concrete state representing sports equipment that is currently in use.
 * In this state, attempting to use it again does nothing.
 */
@Log
public class SportsEquipmentInUseState implements SportsEquipmentState {
    /**
     * Attempts to use the equipment. Since it is already in use, the state remains the same.
     *
     * @param sportsEquipment The sports equipment context.
     * @return This state instance.
     */
    @Override
    public SportsEquipmentState use(SportsEquipment sportsEquipment) {
        log.info(sportsEquipment.getName() + " is still in use.");
        return this;
    }
}