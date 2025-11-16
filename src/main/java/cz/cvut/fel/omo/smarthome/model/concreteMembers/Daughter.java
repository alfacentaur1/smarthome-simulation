package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;

public class Daughter extends HouseHoldMember {

    protected Daughter(String name, int age, Room startRoom) {
        super(name, age, startRoom);
    }

    /**
     * Daughter's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        Optional<HouseholdItem> itemOpt = event.getItemToUse();
        boolean actionSuccess = false;

        if (itemOpt.isPresent() && itemOpt.get().getRoom() != this.currentRoom) {
            System.out.println("    DAD: Moving to " + itemOpt.get().getRoom().getName() + " to handle: " + event.getEventType());
            moveToRoom(itemOpt.get().getRoom());
        }
        switch (event.getEventType()) {
            case FIRE_ALARM:
                actionSuccess = this.saveHamster();
                this.moveToRoom(event.getItemToUse().get().getRoom());
                break;

            case TIME_TO_WAKE_UP:
                actionSuccess = this.turnOffComputer();
                break;

            case BURGLAR_ALARM :
                this.moveToRoom(event.getItemToUse().get().getRoom());
                break;


            default:
                System.out.println("    DAUGHTER: Ignoring event: " + event.getEventType());
                return;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("    DAUGHTER: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Daughter's Unique Actions ---

    private boolean turnOffComputer() {
        System.out.println("    ...Daughter is turning off the computer...");
        return true;
    }

    private boolean saveHamster() {
        System.out.println("    ...Daughter is saving the hamster!...");
        return true;
    }
    private boolean runToGarden(Room room){
        this.moveToRoom(room);
        System.out.println("    ...Daughter is running to the garden...");
        return true;
    }

    // --- Other Inherited Methods ---

    @Override
    public void generateEvent() {
    }
}