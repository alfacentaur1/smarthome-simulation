package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.CoffeeMachine;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Ventilation;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;
import java.util.Random;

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

            case SPORTS_TIME:
                this.startSport(itemOpt);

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
        Random rand = new Random();
        if (this.isInAction) {
            return;
        }

        //60% chance, that dad does nothing - prevent spamming
        double dice = rand.nextDouble();
        if (dice > 0.4) {
            return;
        }

        if (this.house == null) {
            return;
        }
        //tag for fallback to action if first choice fails
        boolean actionStarted = false;

        if (dice < 0.2) {
            actionStarted = trySport();
            if (!actionStarted) {
                actionStarted = tryAppliance();
            }
        } else {
            actionStarted = tryAppliance();
            if (!actionStarted) {
                actionStarted = trySport();
            }
        }
    }
    //DAD can use everything
    //assign implicit prio 10
    private boolean trySport(){
        Optional<SportsEquipment> equipmentOpt = getFreeSportsEquipment(this.house.getAllHouseholdItems());
        if(equipmentOpt.isPresent()){
            Event sportEvent = new Event(
                    "SPORTS_ACTIVITY",
                    equipmentOpt.get().getRoom(),
                    10,
                    EventType.SPORTS_TIME,
                    Optional.of(equipmentOpt.get())
            );
            // dad is his own observer for sports events :)
            this.update(sportEvent);
            return true;
        }
        return false;
    }

    //TODO implement this using state pattern later
    //based on passed instance, call appropriate method on the current instance
    private boolean startSport(Optional<HouseholdItem> itemOpt){
        //if instance is free, use it else return false
        return true;
    };

    //assign implicit prio 10
    private boolean tryAppliance(){
        Optional <Appliance> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if(applianceOpt.isPresent()){
            //decide which appliance to use based on type
            if(applianceOpt.get() instanceof Ventilation){
                Event applianceEvent = new Event(
                        "SHOWER_TIME",
                        applianceOpt.get().getRoom(),
                        10,
                        EventType.SHOWERING,
                        Optional.of(applianceOpt.get())
                );
                this.update(applianceEvent);
                return true;
                // dad is his own observer for appliance events :)
            }
            else if(applianceOpt.get() instanceof CoffeeMachine){
                Event applianceEvent = new Event(
                        "COFFEE_TIME",
                        applianceOpt.get().getRoom(),
                        10,
                        EventType.COFFEE_READY,
                        Optional.of(applianceOpt.get())
                );
                this.update(applianceEvent);
                return true;
            }
        return false;

    }
        return false;
    }

}