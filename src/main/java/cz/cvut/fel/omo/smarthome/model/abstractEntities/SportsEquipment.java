package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentNotInUseState;
import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentState;
import cz.cvut.fel.omo.smarthome.simulation.Room;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

@Getter
@Setter
@Log
public abstract class SportsEquipment extends HouseholdItem {

    protected SportsEquipmentState state;
    public SportsEquipment(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
        this.state = new SportsEquipmentNotInUseState();
    }

    public void use(){
        this.state = this.state.use(this);
    }

    public abstract void startExercise();

    protected void performExercise() {
        if (!this.state.isAvailable()) {
            log.info("    ...Someone tried to use " + getName() + " but it's busy (State: Operational).");
            return;
        }
        this.use();
    }

    public boolean isAvailable(){
        return this.state.isAvailable();
    }

    public boolean isInUse(){
        return this.state.isInUse();
    }
}