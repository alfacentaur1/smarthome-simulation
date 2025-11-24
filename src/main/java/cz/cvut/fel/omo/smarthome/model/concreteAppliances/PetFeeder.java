package cz.cvut.fel.omo.smarthome.model.concreteAppliances;

import cz.cvut.fel.omo.smarthome.model.abstractEntities.Appliance;
import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;
import cz.cvut.fel.omo.smarthome.simulation.Room;

public class PetFeeder extends Appliance {

    private static final double PET_FEEDER_POWER_CONSUMPTION = 1;

    public PetFeeder(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room, PET_FEEDER_POWER_CONSUMPTION);
    }

    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;

        switch (event.getEventType()) {
            case PET_NEEDS_FOOD:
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