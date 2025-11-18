package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentNotInUseState;
import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentOperationalState;
import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentState;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public abstract class SportsEquipment extends HouseholdItem {

    protected SportsEquipmentState state;
    public SportsEquipment(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
        this.state = new SportsEquipmentNotInUseState();
    }

    public void use(){
        this.state = this.state.use(this);
    }

    public boolean isAvailable(){
        return this.state instanceof SportsEquipmentNotInUseState;
    }

    @Override
    public boolean isInUse(){
        if(this.state instanceof SportsEquipmentNotInUseState){
            return true;
        }
        return false;
    }

    public abstract void startExercise();


    protected void performExercise() {
        if (!isAvailable()) {
            System.out.println("    ...Someone tried to use " + getName() + " but it's busy (State: Operational).");
            return;
        }
        this.use();
        this.use();
    }
}