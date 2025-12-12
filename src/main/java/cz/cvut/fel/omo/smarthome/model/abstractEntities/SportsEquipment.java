package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentNotInUseState;
import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentState;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

/**
 * Represents sports equipment in the house.
 */
@Getter
@Setter
@Log
public abstract class SportsEquipment extends HouseholdItem {

    protected SportsEquipmentState state;

    /**
     * Constructs new sports equipment.
     *
     * @param name         name of the equipment
     * @param manufacturer manufacturer
     * @param model        model
     * @param room         room location
     */
    public SportsEquipment(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
        this.state = new SportsEquipmentNotInUseState();
    }

    /**
     * Uses the equipment, changing its state.
     */
    public void use() {
        this.state = this.state.use(this);
    }

    /**
     * Checks availability of the equipment.
     *
     * @return true if available, false otherwise
     */
    public boolean isAvailable() {
        return this.state instanceof SportsEquipmentNotInUseState;
    }

    /**
     * Resets the equipment state to not in use.
     */
    public void resetState() {
        this.state = new SportsEquipmentNotInUseState();
    }
}