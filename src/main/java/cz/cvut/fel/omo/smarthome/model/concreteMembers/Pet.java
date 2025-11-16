package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.PetFeeder;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;

public class Pet extends HouseHoldMember {

    protected Pet(String name, int age, Room startRoom) {
        super(name, age, startRoom);
    }

    /**
     * Pet's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        Optional<HouseholdItem> itemOpt = event.getItemToUse();
        if (itemOpt.isPresent() && itemOpt.get().getRoom() != this.currentRoom) {
            System.out.println("    PET: Moving to " + itemOpt.get().getRoom().getName() + " to handle: " + event.getEventType());
            moveToRoom(itemOpt.get().getRoom());
        }

        switch (event.getEventType()) {

            case PET_NEEDS_FOOD:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.eat((Appliance) itemOpt.get());
                }
                break;

            case FIRE_ALARM:
                System.out.println("    PET (" + getName() + "): BARK BARK BARK!");
                actionSuccess = this.panic();
                break;

            case BURGLAR_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                break;

            default:
                System.out.println("    PET (" + getName() + "): Unknown event.");
                return;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Pet's Unique Actions ---

    private boolean eat(Appliance petFeeder) {
        if( !petFeeder.isInUse() && petFeeder.getUsageLifetime() >0){
            petFeeder.setInUse(true);
            petFeeder.useAppliance();
            petFeeder.setInUse(false);
            System.out.println("    ...Pet is eating...");
            return true;
        } else {
            System.out.println("    ...Pet has no food to eat...");
            return false;
        }

    }

    private boolean panic(){
        System.out.println("    ...Pet is running around panicked...");
        return true;
    }

    private boolean runToGarden(Room room){
        this.moveToRoom(room);
        System.out.println("    ...Pet is running to the garden to escape the burglar...");
        return true;
    }

    // --- Other Inherited Methods ---

    @Override
    public void generateEvent() { }

}