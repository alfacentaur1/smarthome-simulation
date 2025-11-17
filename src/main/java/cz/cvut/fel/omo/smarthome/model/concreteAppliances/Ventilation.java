package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Ventilation extends Appliance {

    public Ventilation(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    protected void processEvent(Event event) {
        switch (event.getEventType()) {
            case LOW_HUMIDITY_DETECTED:
            case SMOKE_DETECTED:
                this.turnOn();
                break;
            default:
                //no action needed for other events
                break;
        }

        //assuming the action is always succeeds in starting, and the state handles whether it can actually be performed.
        handledEvents.add(event);

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

//    private boolean turnOn() {
//        if (this.isInUse() || this.getUsageLifetime() <= 0) return false;
//        this.setInUse(true);
//        this.useAppliance();
//        this.decreaseUsageLifetime();
//        System.out.println("    ...Ventilation is turning ON...");
//        return true;
//    }
//
//    @Override
//    public boolean turnOff() {
//        if (!this.isInUse()) return true;
//        this.setInUse(false);
//        System.out.println("    ...Ventilation is turning OFF...");
//        return true;
//    }
}