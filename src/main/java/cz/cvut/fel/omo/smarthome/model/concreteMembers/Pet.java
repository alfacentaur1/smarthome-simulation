package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;

import java.util.List;

public class Pet extends HouseHoldMemberActions {

    protected Pet(List<Appliance> allowedAppliances, List<Event> handledEvents, List<Event> canHandleEvents, List<Event> canGenerateEvents) {
        super(allowedAppliances, handledEvents, canHandleEvents, canGenerateEvents);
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
}
