package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class WateringSystem extends Appliance {

    public WateringSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case TIME_TO_WATER:
                actionSuccess = this.startWatering();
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

    private boolean startWatering() {
        if (this.isInUse() || this.getUsageLifetime() <= 0) return false;
        this.setInUse(true);
        this.useAppliance();
        System.out.println("    ...Watering system is starting to water plants...");
        return true;
    }

    private boolean stopWatering() {
        if (!this.isInUse()) return true;
        this.setInUse(false);
        System.out.println("    ...Watering system is stopping...");
        return true;
    }
}