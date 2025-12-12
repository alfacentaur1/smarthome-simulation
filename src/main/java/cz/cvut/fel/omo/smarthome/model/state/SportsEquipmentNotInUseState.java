package cz.cvut.fel.omo.smarthome.model.state;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;
import lombok.extern.java.Log;

/**
 * Concrete state representing sports equipment that is currently not in use and is available.
 */
@Log
public class SportsEquipmentNotInUseState implements SportsEquipmentState {
    /**
     * Attempts to use the equipment, transitioning it to the {@link SportsEquipmentInUseState}.
     *
     * @param sportsEquipment The sports equipment context.
     * @return A new {@link SportsEquipmentInUseState} instance.
     */
    @Override
    public SportsEquipmentState use(SportsEquipment sportsEquipment) {
        log.info(sportsEquipment.getName() + " is now in use.");
        return new SportsEquipmentInUseState();
    }
}