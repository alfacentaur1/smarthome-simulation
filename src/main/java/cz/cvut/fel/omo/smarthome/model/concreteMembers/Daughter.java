package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.observer.Subject;

import java.util.List;

public class Daughter extends HouseHoldMember implements Observer {
    protected Daughter( List<Event> handledEvents) {
        super( handledEvents);
    }

    @Override
    protected void reactToEvent(Event event) {

    }

    @Override
    public void generateEvent() {

    }

    @Override
    public void useSportsEquipment(SportsEquipment sportsEquipment) {

    }

    @Override
    public void useAppliance(Appliance appliance) {

    }

    @Override
    public void repairAppliance(Appliance appliance) {

    }

    @Override
    public void moveToRoom(Room room) {

    }

    public void turnOffComputer() {
        // Implementation of turning off the computer
    }

    public void saveHamster(){
        // Implementation of saving the hamster
    }

    @Override
    public void update(Subject subject) {

    }

    @Override
    public void update(Event event) {

    }
}
