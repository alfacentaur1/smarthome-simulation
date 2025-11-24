package cz.cvut.fel.omo.smarthome.model.abstractEntities;

import cz.cvut.fel.omo.smarthome.model.eventLogic.Event;

import java.util.Optional;

public interface MemberActions {
    private void processEvent(Event event) {}
    public void updateSimulationTick();
    public Optional<Event> generateEvent();

}
