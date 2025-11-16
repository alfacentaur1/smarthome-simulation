package cz.cvut.fel.omo.smarthome.model;

public abstract class SportsEquipment extends Appliance{
    protected String currentState;
    protected boolean isInUse;

    public SportsEquipment(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    public abstract void startExercise();
}
