package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentNotInUseState;
import cz.cvut.fel.omo.smarthome.model.state.SportsEquipmentState;
import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class SportsEquipment extends HouseholdItem {
    protected SportsEquipmentState state;


    public SportsEquipment(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    public void use(){
        this.state = state.use(this);
    }

    public boolean isAvailable(){
        return !(this.state instanceof SportsEquipmentNotInUseState);
    }

    @Override
    public boolean isInUse(){
        if(this.state instanceof SportsEquipmentNotInUseState){
            return true;
        }
        return false;
    }

    public abstract void startExercise();


}
