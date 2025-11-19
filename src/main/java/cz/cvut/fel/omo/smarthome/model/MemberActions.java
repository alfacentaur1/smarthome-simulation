package cz.cvut.fel.omo.smarthome.model;

import java.util.Optional;

public interface MemberActions {
    private void processEvent(Event event) {}
    public void updateSimulationTick();
    public Optional<Event> generateEvent();

}
