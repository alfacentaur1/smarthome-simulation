package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Door extends Appliance {

    public Door(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case FIRE_ALARM, BURGLAR_ALARM:
                actionSuccess = this.unlock();
                break;
            case EVENING_MODE:
                actionSuccess = this.lock();
                break;
            case TIME_TO_WAKE_UP:
                actionSuccess = this.unlock();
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

    private boolean lock() {
        if (this.isInUse() || this.getUsageLifetime() <= 0) return false;
        this.setInUse(true);
        this.updatePowerAndLifetimeUsage();
        System.out.println("Door " + this.getName() + " locked.");
        this.setInUse(false);
        this.completeCurrentAction();
        return true;

    }
    private boolean unlock() {
        if (this.isInUse() || this.getUsageLifetime() <= 0) return false;
        this.setInUse(true);
        this.updatePowerAndLifetimeUsage();
        System.out.println("    ...Door " + getName() + " is unlocking for safety...");
        this.setInUse(false);
        this.completeCurrentAction();
        return true;
    }
}