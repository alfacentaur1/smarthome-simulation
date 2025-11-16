package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class AlarmSystem extends Appliance {

    public AlarmSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);

    }

    /**
     * The AlarmSystem's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case BURGLAR_ALARM:
                this.playAlarmSound();
                this.callPolice();
                completeCurrentAction(); // This is a fast action
                break;

            case FIRE_ALARM:
                this.playAlarmSound();
                this.unlockALlDoors();
                this.callEmergencyServices();
                completeCurrentAction(); // This is a fast action
                break;

            default:
                completeCurrentAction(); // Ignore other events
                break;
        }
        handledEvents.add(event);
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Unique Actions ---
    public void playAlarmSound() {
        System.out.println("    ...WEE WOO WEE WOO! Alarm is sounding!...");
    }
    public void unlockALlDoors() {
        System.out.println("    ...All doors unlocked for escape...");
    }
    public void callEmergencyServices() {
        System.out.println("    ...Calling 112...");
    }
    public void callPolice() {
        System.out.println("    ...Calling 158...");
    }
}