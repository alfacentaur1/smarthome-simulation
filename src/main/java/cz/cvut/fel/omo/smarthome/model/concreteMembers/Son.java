package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;

public class Son extends HouseHoldMember {

    protected Son(String name, int age, Room startRoom) {
        super(name, age, startRoom);
    }

    /**
     * Son's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {
        Optional<HouseholdItem> itemOpt = event.getItemToUse();
        boolean actionSuccess = false;

        // 1. check if the event is in a different room, if so, move there
        if (itemOpt.isPresent() && itemOpt.get().getRoom() != this.currentRoom) {
            System.out.println("    DAD: Moving to " + itemOpt.get().getRoom().getName() + " to handle: " + event.getEventType());
            moveToRoom(itemOpt.get().getRoom());
        }
        switch (event.getEventType()) {
            case STUDY:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.drinkCoffee((Appliance) itemOpt.get());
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

            case SHOWERING:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.startShowering((Appliance) itemOpt.get());
                }
                break;

            case HUNGER:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.eat((Appliance) itemOpt.get());
                }
                break;

            default:
                System.out.println("    SON: Ignoring event: " + event.getEventType());
                break;
        }


        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            System.out.println("    SON: Action " + event.getEventType() + " failed. Re-queuing.");
            this.todoList.add(event);
        }

        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Son's Unique Actions ---

    private boolean drinkCoffee(Appliance coffeeMachine){
        if(coffeeMachine.isInUse()){
            return false;
        }
        if(coffeeMachine.getUsageLifetime() <=0){
            return false;
        }
        coffeeMachine.setInUse(true);
        coffeeMachine.updatePowerAndLifetimeUsage();
        coffeeMachine.setInUse(false);
        return true;
    }

    private boolean startShowering(Appliance ventilator){
        if(ventilator.isInUse()){
            return false;
        }
        if(ventilator.getUsageLifetime() <=0){
            return false;
        }
        ventilator.setInUse(true);
        ventilator.updatePowerAndLifetimeUsage();
        System.out.println("    ...Son is showering...");
        ventilator.setInUse(false); // Free the shower
        return true;
    }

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
        System.out.println("    ...Son is eating...");
        return true;
    }

    // --- Other Inherited Methods ---

    @Override
    public void generateEvent() { }

}