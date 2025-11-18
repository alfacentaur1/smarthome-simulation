package cz.cvut.fel.omo.smarthome.model.concreteEquipment;

import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.SportsEquipment;

public class Dumbbells extends SportsEquipment {
    public Dumbbells(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }

    @Override
    public void startExercise() {
        this.performExercise();
    }

}
