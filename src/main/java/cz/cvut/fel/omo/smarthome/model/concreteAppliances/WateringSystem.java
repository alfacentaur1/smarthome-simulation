package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class WateringSystem extends Appliance {

    public WateringSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    /**
     * The WateringSystem's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case TIME_TO_WATER:
                this.startWatering();
                completeCurrentAction();
                break;

            default:
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Unique Actions ---
    public void startWatering() {
        System.out.println("    ...Watering system is starting to water plants...");
    }
    public void stopWatering() {
        System.out.println("    ...Watering system is stopping...");
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}