package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.visitor.Element;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public abstract class SportsEquipment extends HouseholdItem {
    protected String currentState;
    protected boolean isInUse;


    public SportsEquipment(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    public abstract void startExercise();


}
