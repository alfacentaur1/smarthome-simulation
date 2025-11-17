package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.EventType;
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
                actionSuccess = this.close();
                break;
            case TIME_TO_WAKE_UP:
                actionSuccess = this.open();
                break;
            default:
                actionSuccess = true;
                break;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            this.todoList.add(event);
        }
        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    private boolean open() {
        if (this.isInUse() || this.getUsageLifetime() <= 0) return false;
        this.setInUse(true);
        this.useAppliance();
        System.out.println("    ...Blinds are opening...");
        this.setInUse(false);
        return true;
    }

    private boolean close() {
        if (this.isInUse() || this.getUsageLifetime() <= 0) return false;
        this.setInUse(true);
        this.useAppliance();
        System.out.println("    ...Blinds are closing...");
        this.setInUse(false);
        return true;
    }
}