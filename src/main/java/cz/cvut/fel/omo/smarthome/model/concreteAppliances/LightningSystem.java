package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public class LightningSystem extends Appliance {

    public LightningSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case BURGLAR_ALARM:
            case TIME_TO_WAKE_UP:
            case EVENING_MODE:
                actionSuccess = this.performInstantAction();
                break;
            default:
                actionSuccess = true;
                break;
        }

        if (actionSuccess) handledEvents.add(event);
        else this.todoList.add(event);

        completeCurrentAction();
    }

}