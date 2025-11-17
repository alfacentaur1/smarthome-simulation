package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class CoffeeMachine extends Appliance {

    public CoffeeMachine(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case TIME_TO_WAKE_UP:
                actionSuccess = this.makeCoffee();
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


    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    private boolean makeCoffee() {
        if (this.isInUse() || this.getUsageLifetime() <= 0) return false;
        this.setInUse(true);
        this.useAppliance();
        System.out.println("    ...Coffee machine is brewing coffee...");
        System.out.println("    ...Coffee is ready...");
        this.setInUse(false);
        this.completeCurrentAction();
        return true;
    }


}