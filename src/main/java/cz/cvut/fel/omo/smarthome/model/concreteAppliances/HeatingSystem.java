package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public class HeatingSystem extends Appliance {

    private static final double HEATING_SYSTEM_POWER_CONSUMPTION = 1;

    public HeatingSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room,  HEATING_SYSTEM_POWER_CONSUMPTION);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case TEMPERATURE_LOW:
                actionSuccess = this.turnOnState();
                break;
            case TEMPERATURE_HIGH:
                actionSuccess = this.turnOffState();
                break;
            default:
                break;
        }

        if (actionSuccess) handledEvents.add(event);
        else this.todoList.add(event);

        completeCurrentAction();
    }


}