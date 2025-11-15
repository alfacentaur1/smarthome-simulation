package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;

import java.util.List;

public class Dad extends HouseHoldMemberActions {

    protected Dad(List<Appliance> allowedAppliances, List<Event> handledEvents, List<Event> canHandleEvents, List<Event> canGenerateEvents) {
        super(allowedAppliances, handledEvents, canHandleEvents, canGenerateEvents);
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

}
