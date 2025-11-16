package cz.cvut.fel.omo.smarthome.model.concreteEquipment;

import cz.cvut.fel.omo.smarthome.model.Event;
import cz.cvut.fel.omo.smarthome.model.Room;
import cz.cvut.fel.omo.smarthome.model.SportsEquipment;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

public class Bicycle extends SportsEquipment {
    public Bicycle(String name, String manufacturer, String model, Room room) {
        super(name, manufacturer, model, room);
    }


    @Override
    public void startExercise() {

    }

}
