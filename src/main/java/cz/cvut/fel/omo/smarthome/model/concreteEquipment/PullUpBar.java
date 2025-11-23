package cz.cvut.fel.omo.smarthome.model.concreteEquipment;

import cz.cvut.fel.omo.smarthome.simulation.Room;
import cz.cvut.fel.omo.smarthome.model.abstractEntities.SportsEquipment;

public class PullUpBar extends SportsEquipment {
    public PullUpBar(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    public void startExercise() {
        this.performExercise();
    }


}
