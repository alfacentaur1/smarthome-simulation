package cz.cvut.fel.omo.smarthome.model;

public interface MemberActions {
    private void processEvent(Event event) {}
    public void updateSimulationTick();
    public void generateEvent();

}
