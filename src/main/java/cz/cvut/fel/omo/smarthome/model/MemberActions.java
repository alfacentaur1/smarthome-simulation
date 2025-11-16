package cz.cvut.fel.omo.smarthome.model;

public interface MemberActions {
    public void generateEvent();
    private void processEvent(Event event) {}
    public void updateSimulationTick();
}
