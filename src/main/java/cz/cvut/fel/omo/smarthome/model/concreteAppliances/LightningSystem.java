package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.EventType;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class LightningSystem extends Appliance {

    public LightningSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    /**
     * The LightningSystem's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {

            case BURGLAR_ALARM:
                actionSuccess = this.turnOnLights("ALARM_FLASH");
                break;

            case TIME_TO_WAKE_UP:
                actionSuccess = this.turnOnLights("GENTLE_WAKEUP");
                break;

            case EVENING_MODE:
                actionSuccess = this.turnOnLights("DIMMED_EVENING");
                break;

            default:
                actionSuccess = true;
                break;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("    LIGHTS: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    private boolean turnOnLights(String mode) {
        if (this.isInUse()) {
            System.out.println("    ...Lights are already busy with another command.");
            return false;
        }
        if (this.getUsageLifetime() <= 0) {
            System.out.println("    ...Lights are broken.");
            return false;
        }

        this.setInUse(true);
        this.useAppliance();
        System.out.println("    ...Lights turning ON (Mode: " + mode + ")...");
        this.setInUse(false);
        return true;
    }

    private boolean turnOffLights() {
        this.setInUse(true);
        this.useAppliance();
        System.out.println("    ...Lights turning OFF...");
        this.setInUse(false);
        return true;
    }
}