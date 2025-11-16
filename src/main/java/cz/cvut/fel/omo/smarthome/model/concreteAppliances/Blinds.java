package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Blinds extends Appliance {

    public Blinds(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    /**
     * The Blinds' unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case HIGH_WIND_DETECTED: // e.g., from WindSensor
                this.close();
                completeCurrentAction();
                break;

            case TIME_TO_WAKE_UP: // e.g., from TimeSensor
                this.open();
                completeCurrentAction();
                break;

            default:
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Unique Actions ---
    public void open() {
        System.out.println("    ...Blinds are opening...");
    }
    public void close() {
        System.out.println("    ...Blinds are closing due to high wind...");
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}