package cz.cvut.fel.omo.smarthome.model.concreteMembers;
import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;

public class Mom extends HouseHoldMember {

    protected Mom(String name, int age, Room startRoom) {
        super(name, age, startRoom);
    }

    /**
     * Mom's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        boolean actionSuccess = false;
        Optional<HouseholdItem> itemOpt = event.getItemToUse();


        // 1. check if the event is in a different room, if so, move there
        if (itemOpt.isPresent() && itemOpt.get().getRoom() != this.currentRoom) {
            System.out.println("    MOM: Moving to " + itemOpt.get().getRoom().getName() + " to handle: " + event.getEventType());
            moveToRoom(itemOpt.get().getRoom());
        }
        switch (event.getEventType()) {
            case TIME_TO_COOK:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.startCooking((Appliance) itemOpt.get());
                }
                break;

            case FIRE_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            case BURGLAR_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            case TIME_TO_WATER:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.startWatering((Appliance) itemOpt.get());
                }
                break;

            default:
                System.out.println("MOM: Ignoring event: " + event.getEventType());
                return;

        }

        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("MOM: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public void generateEvent() {

    }

    @Override
    protected boolean tryAppliance() {
        return false;
    }

    // --- Mom's Unique Actions ---

    private boolean startCooking(Appliance fridge) {
        if(fridge.isInUse()){
            return false;
        }
        if(fridge.getUsageLifetime() <=0){
            return false;
        }
        fridge.setInUse(true);
        fridge.updatePowerAndLifetimeUsage();
        fridge.setInUse(false);
        System.out.println("...Mom is starting to cook dinner...");
        return true;
    }

    private boolean startWatering(Appliance wateringSystem) {
        if(wateringSystem.isInUse()){
            return false;
        }
        if(wateringSystem.getUsageLifetime() <=0){
            return false;
        }
        wateringSystem.setInUse(true);
        wateringSystem.updatePowerAndLifetimeUsage();
        wateringSystem.setInUse(false);
        System.out.println("...Mom is starting to water the plants...");
        return true;
    }

}