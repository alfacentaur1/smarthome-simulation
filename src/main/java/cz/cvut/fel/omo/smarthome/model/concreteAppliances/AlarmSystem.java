package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class AlarmSystem extends Appliance {

    public AlarmSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case BURGLAR_ALARM:
                actionSuccess = this.activateAlarm(true);
                break;

            case FIRE_ALARM:
                actionSuccess = this.activateAlarm(false);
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

    private boolean activateAlarm(boolean isBurglar) {
        if (this.isInUse()) return false;

        this.setInUse(true);
        this.updatePowerAndLifetimeUsage();
        this.decreaseUsageLifetime();

        this.playAlarmSound();
        if (isBurglar) {
            this.callPolice();
        } else {
            this.unlockALlDoors();
            this.callEmergencyServices();
        }

        this.setInUse(false);
        return true;
    }

    private void playAlarmSound() {
        System.out.println("    ...WEE WOO WEE WOO! Alarm is sounding!...");
    }
    private void unlockALlDoors() {
        System.out.println("    ...All doors unlocked for escape...");
    }
    private void callEmergencyServices() {
        System.out.println("    ...Calling 112...");
    }
    private void callPolice() {
        System.out.println("    ...Calling 158...");
    }
}