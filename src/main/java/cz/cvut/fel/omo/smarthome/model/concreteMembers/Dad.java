package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;

public class Dad extends HouseHoldMember {

    protected Dad(String name, int age, Room room) {
        super(name, age,room);
    }

    /**
     * Dad's unique "brain".
     */
    @Override
    protected void processEvent(Event event) {

        Optional<HouseholdItem> itemOpt = event.getItemToUse();
        boolean actionSuccess = false;

        if (itemOpt.isPresent()) {
            HouseholdItem item = itemOpt.get();
            //if is not allowed to use, skip
            if (!isAllowedToUse(item)) {
                System.out.println("    DAD: I'm not allowed to use" + item.getName());
                completeCurrentAction();
                return;
            }
            //if the event is in a different room, move there
            if (item.getRoom() != this.currentRoom) {
                System.out.println("    DAD: Moving to " + item.getRoom().getName() + " due to: " + event.getEventType());
                moveToRoom(item.getRoom());
            }
        }

        // 2. based on observers echo, decide what to do
        switch (event.getEventType()) {


            case PIPE_LEAK:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.closeMainWaterValve((Appliance) itemOpt.get());
                }
                break;

            case REPAIR_NEEDED:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.repairAppliance((Appliance)itemOpt.get());
                }
                break;

            case COFFEE_READY:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.drinkCoffee((Appliance) itemOpt.get());
                }
                break;
            case FIRE_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            case SHOWERING:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance) {
                    actionSuccess = this.startShowering((Appliance) itemOpt.get());
                }
                break;

            case BURGLAR_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            default:
                System.out.println("    DAD: Ignoring event: " + event.getEventType());
                return;
        }

        //3. if action succeeded, add to handled events, else re-add to list as to-do
        if (actionSuccess) {
            handledEvents.add(event);
        } else {
            todoList.add(event);
            System.out.println("    DAD: Action " + event.getEventType() + " failed (e.g., item busy).");
        }

        // 4. Free up Dad for the next task
        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }

    // --- Dad's Unique Actions ---

    private boolean closeMainWaterValve(Appliance wateringSystem) {
        wateringSystem.setInUse(false);
        //we are not checking lifetime, because in real life, closing valve does not wear it out
        wateringSystem.updatePowerAndLifetimeUsage();
        System.out.println("    ...Dad is closing the main water valve...");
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
        System.out.println("    ...Dad is showering...");
        ventilator.setInUse(false); // Free the shower
        return true;
    }

    private boolean repairAppliance(Appliance item) {
        System.out.println("    ...Dad is repairing " + item.getName() + "...");
        item.repair();
        return true;
    }

    private boolean startShower(Appliance shower){
        if(shower.isInUse()){
            System.out.println("    ...Dad CAN'T shower, shower is busy.");
            return false;
        }
        if(shower.getUsageLifetime() <=0){
            System.out.println("    ...Dad CAN'T shower, shower is broken.");
            return false;
        }
        shower.setInUse(true);
        shower.updatePowerAndLifetimeUsage();
        System.out.println("    ...Dad is starting to shower...");
        shower.setInUse(false); // Free the shower
        return true;
    }

    private boolean drinkCoffee(Appliance coffeeMachine) {
        if (coffeeMachine.isInUse()) {
            System.out.println("    ...Dad CAN'T drink coffee, machine is busy.");
            return false;
        }
        if (coffeeMachine.getUsageLifetime() <= 0) {
            System.out.println("    ...Dad CAN'T drink coffee, machine is broken.");
            return false;
        }


        coffeeMachine.setInUse(true);
        coffeeMachine.updatePowerAndLifetimeUsage();
        System.out.println("    ...Dad is drinking coffee...");
        coffeeMachine.setInUse(false); // Free the machine
        return true;
    }

    @Override
    public void generateEvent(){
        double dice = Math.random();
        //if dad is busy, he cannot generate new events
        if(this.isInAction){
            return;
        }

        // 40% chance dad does nothing - prevent spamming :)
        if(dice > 0.4){
            return;
        }




    }



}