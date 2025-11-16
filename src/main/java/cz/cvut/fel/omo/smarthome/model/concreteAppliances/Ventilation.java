package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Ventilation extends Appliance {

    public Ventilation(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    /**
     * The Ventilation's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case LOW_HUMIDITY_DETECTED:
                this.turnOn();
                completeCurrentAction();
                break;

            case SMOKE_DETECTED:
                this.turnOn(); // Get smoke out
                completeCurrentAction();
                break;

            default:
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Unique Actions ---
    public void turnOn() {
        System.out.println("    ...Ventilation is turning ON...");
    }
    public void turnOff() {
        System.out.println("    ...Ventilation is turning OFF...");
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}