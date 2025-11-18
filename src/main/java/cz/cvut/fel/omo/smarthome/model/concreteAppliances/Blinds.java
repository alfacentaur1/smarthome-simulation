package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Blinds extends Appliance {

    public Blinds(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case HIGH_WIND_DETECTED:
            case TIME_TO_WAKE_UP:
                actionSuccess = this.performInstantAction();
                break;
            default:
                actionSuccess = true;
                break;
        }

        if (actionSuccess) handledEvents.add(event);
        else this.todoList.add(event);

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}