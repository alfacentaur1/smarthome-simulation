package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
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

        switch (event.getEventType()) {

            case BURGLAR_ALARM:
                this.turnOnLights(event.getRoom()); // Scare the burglar
                completeCurrentAction();
                break;

            case TIME_TO_WAKE_UP:
                this.turnOnLights(event.getRoom()); // Gently
                completeCurrentAction();
                break;

            case EVENING_MODE:
                this.turnOffLights(event.getRoom());
                completeCurrentAction();
                break;

            default:
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Unique Actions ---
    public void turnOnLights(Room room) {
        System.out.println("    ...Lights are turning ON in " + room.getName() + "...");
    }
    public void turnOffLights(Room room) {
        System.out.println("    ...Lights are turning OFF in " +  room.getName() + "...");
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}