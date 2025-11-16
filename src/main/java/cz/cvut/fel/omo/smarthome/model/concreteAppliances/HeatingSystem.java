package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class HeatingSystem extends Appliance {

    public HeatingSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    /**
     * The HeatingSystem's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case TEMPERATURE_LOW:
                this.startHeating();
                completeCurrentAction();
                break;

            default:
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Unique Actions ---
    public void startHeating() {
        System.out.println("    ...HeatingSystem is starting to heat...");
    }
    public void stopHeating() {
        System.out.println("    ...HeatingSystem is stopping...");
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}