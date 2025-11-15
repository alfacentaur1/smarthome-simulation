package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.observer.Subject;

import java.util.List;

public class Dad extends HouseHoldMember implements Observer {


    protected Dad(String name, int age) {
        super(name, age);
    }

    @Override
    public void update(Subject subject) {
        // Implementation of update method
        }

    @Override
    public void generateEvent() {

    }

    public void repairAppliance(Appliance appliance) {
        // Implementation of repairing an appliance
    }

    @Override
    public void moveToRoom(Room room) {

    }

    public void useSportsEquipment(SportsEquipment sportsEquipment) {
        // Implementation of using sports equipment
    }

    public void useAppliance(Appliance appliance) {
        // Implementation of using an appliance
    }

    public void callPolice() {
        // Implementation of calling the police
    }

    public void startShowering(){

    }

    public void closeMainWaterValve(){}


    @Override
    public void update(Event event) {

    }
}
