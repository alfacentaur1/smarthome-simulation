package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public class Blinds extends Appliance {

    private static final double BLINDS_POWER_CONSUMPTION = 1;

    public Blinds(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, BLINDS_POWER_CONSUMPTION);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case HIGH_WIND_DETECTED:
            case TIME_TO_WAKE_UP:
                actionSuccess = this.performInstantAction();
                break;
            default:
                break;
        }

        if (actionSuccess) handledEvents.add(event);
        else this.todoList.add(event);

        completeCurrentAction();
    }
}