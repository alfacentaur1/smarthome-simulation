package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.observer.Observer;
import cz.cvut.fel.omo.smarthome.model.observer.Subject;

import java.util.List;
import java.util.function.Consumer;

public class Son extends HouseHoldMember {
    protected Son( List<Event> handledEvents) {
        super( handledEvents);
    }

    @Override
    protected void reactToEvent(Event event) {
        // Najdi v mapě správnou reakci...
        Consumer<Event> handler = eventHandlers.get(event.getType());

        if (handler != null) {
            // ...a pokud existuje, spusť ji.
            handler.accept(event);
        } else {
            // Event, na který syn nereaguje (třeba APPLIANCE_BROKEN), ignoruje.
            System.out.println("SYN: Ignoruju event " + event.getType());
        }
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

    public void turnOffAlarm(){

    }

}
