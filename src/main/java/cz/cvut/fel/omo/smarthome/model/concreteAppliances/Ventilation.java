package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public class Ventilation extends Appliance {

    private static final double VENTILATION_POWER_CONSUMPTION = 1;

    public Ventilation(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, VENTILATION_POWER_CONSUMPTION);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        switch (event.getEventType()) {
            case FIRE_ALARM, SHOWERING, TIME_TO_COOK:
                actionSuccess = this.turnOnState();
                break;
            default:
                break;
        }

        if (actionSuccess) handledEvents.add(event);
        else this.todoList.add(event);

        completeCurrentAction();
    }

}