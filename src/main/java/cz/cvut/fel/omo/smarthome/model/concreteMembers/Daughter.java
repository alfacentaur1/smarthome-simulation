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
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            case TIME_TO_WAKE_UP:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.getBlindsUp(event.getRoom(), (Appliance) event.getItemToUse().get());
                }
                break;

            case BURGLAR_ALARM :
                this.moveToRoom(event.getItemToUse().get().getRoom());
                break;

            case HUNGER:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.eat((Appliance) event.getItemToUse().get());
                }
                break;


            default:
                System.out.println("DAUGHTER: Ignoring event: " + event.getEventType());
                return;
        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("DAUGHTER: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    public boolean getBlindsUp(Room room, Appliance blinds) {
        if(blinds.isInUse()){
            return false;
        }
        if(this.currentRoom != room){
            this.moveToRoom(room);
        }
        if(blinds.getUsageLifetime() <=0){
            return false;
        }
        blinds.setInUse(true);
        blinds.updatePowerAndLifetimeUsage();
        blinds.setInUse(false);
        System.out.println("    ...Daughter is raising the blinds...");
        return true;
    }

    // --- Daughter's Unique Actions ---


    private boolean eat(Appliance fridge) {
        if (fridge.isInUse()) {
            return false;
        }
        if (fridge.getUsageLifetime() <= 0) {
            return false;
        }
        fridge.setInUse(true);
        fridge.updatePowerAndLifetimeUsage();
        fridge.setInUse(false);
        System.out.println("...Son is eating...");
        return true;
    }

    // --- Other Inherited Methods ---

    @Override
    public void generateEvent() {
    }
}