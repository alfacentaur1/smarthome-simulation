package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.Appliance;
import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Fridge extends Appliance {

    public Fridge(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    /**
     * The Fridge is a "dumb" appliance.
     * It doesn't react to events, it only gets used.
     * The FridgeItemsSensor is the smart part.
     */
    @Override
    protected void processEvent(Event event) {
        // This appliance is not smart, so it ignores all events
        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}