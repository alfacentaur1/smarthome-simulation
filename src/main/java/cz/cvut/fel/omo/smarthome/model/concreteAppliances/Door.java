package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public class Door extends Appliance {

    private static final double DOOR_POWER_CONSUMPTION = 0.5;

    public Door(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, DOOR_POWER_CONSUMPTION);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case FIRE_ALARM:
            case BURGLAR_ALARM:
            case TIME_TO_WAKE_UP:
            case EVENING_MODE:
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