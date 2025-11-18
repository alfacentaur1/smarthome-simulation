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
     * the Fridge is a "dumb" appliance.
     * it doesn't react to events actively (like alarms).
     * it is mostly used by humans handling HUNGER events or TIME_TO_COOK.
     */
    @Override
    protected void processEvent(Event event) {


        handledEvents.add(event);
        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}