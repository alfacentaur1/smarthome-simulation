package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public class WateringSystem extends Appliance {

    private static final double WATERING_SYSTEM_POWER_CONSUMPTION = 1;

    public WateringSystem(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, WATERING_SYSTEM_POWER_CONSUMPTION);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case LOW_HUMIDITY_DETECTED:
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