package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class PetFeeder extends Appliance {

    public PetFeeder(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    /**
     * The PetFeeder's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        switch (event.getEventType()) {

            case PET_NEEDS_FOOD: // Reacts to the pet
                this.dispenseFood();
                completeCurrentAction();
                break;

            default:
                completeCurrentAction();
                break;
        }
        handledEvents.add(event);
    }

    // --- Unique Actions ---
    public void dispenseFood() {
        System.out.println("    ...Pet Feeder is dispensing food...");
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}