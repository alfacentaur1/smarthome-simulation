package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class PetFeeder extends Appliance {

    public PetFeeder(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case PET_NEEDS_FOOD:
                actionSuccess = this.dispenseFood();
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

    private boolean dispenseFood() {
        if (this.isInUse() || this.getUsageLifetime() <= 0) return false;
        this.setInUse(true);
        this.useAppliance();
        System.out.println("    ...Pet Feeder is dispensing food...");
        this.setInUse(false);
        return true;
    }
}