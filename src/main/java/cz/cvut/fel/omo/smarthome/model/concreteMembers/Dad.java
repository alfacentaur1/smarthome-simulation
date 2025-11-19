package cz.cvut.fel.omo.smarthome.model.concreteMembers;

import cz.cvut.fel.omo.smarthome.model.*;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.CoffeeMachine;
import cz.cvut.fel.omo.smarthome.model.concreteAppliances.Ventilation;
import cz.cvut.fel.omo.smarthome.model.concreteEquipment.*;
import cz.cvut.fel.omo.smarthome.model.proxy.ApplianceInterface;
import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.Optional;
import java.util.Set;

public class Dad extends HouseHoldMember {
    private static final Set<Class<? extends HouseholdItem>> DEFAULT_ALLOWED_TYPES = Set.of(
            PullUpBar.class,
            Dumbbells.class,
            HangBoard.class,
            JogaMat.class,
            Treadmill.class
    );
    protected Dad(String name, int age, Room room) {
        super(name, age, room);
        this.allowedItems.addAll(DEFAULT_ALLOWED_TYPES);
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
            if (item.getRoom() != this.currentRoom) {
                moveToRoom(item.getRoom());
            }
        }

        switch (event.getEventType()) {
            case PIPE_LEAK:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.closeMainWaterValve((Appliance) itemOpt.get());
                break;

            case REPAIR_NEEDED:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.repairAppliance((Appliance) itemOpt.get());
                break;

            case COFFEE_READY:
            case SHOWERING:
                if (itemOpt.isPresent() && itemOpt.get() instanceof Appliance)
                    actionSuccess = this.useAppliance((Appliance) itemOpt.get());
                break;

            case FIRE_ALARM:
            case BURGLAR_ALARM:
                this.moveToRoom(event.getItemToUse().get().getRoom());
                actionSuccess = true;
                break;

            case SPORTS_TIME:
                actionSuccess = true; // Sport logic here
                break;

            default:
                return;
        }

        if (actionSuccess) handledEvents.add(event);
        else todoList.add(event);

        // 4. Free up Dad for the next task
        completeCurrentAction();
    }

    @Override
    public void accept(ReportVisitor visitor) { visitor.visit(this); }

    private boolean closeMainWaterValve(Appliance wateringSystem) {
        wateringSystem.setInUse(false);
        wateringSystem.updatePowerAndLifetimeUsage();
        System.out.println("    ...Dad is closing the main water valve...");
        return true;
    }

    private boolean startShowering(Appliance ventilator){
//        if(ventilator.isInUse()){
//            return false;
//        }
//        if(ventilator.getUsageLifetime() <=0){
//            return false;
//        }
//        ventilator.setInUse(true);
//        ventilator.updatePowerAndLifetimeUsage();
        System.out.println("    ...Dad is showering...");
//        ventilator.setInUse(false); // Free the shower
        ventilator.use();
        return true;
    }

    private boolean repairAppliance(Appliance item) {
        System.out.println("    ...Dad is repairing " + item.getName() + "...");
        item.repair();
        return true;
    }

    @Override
    protected boolean tryAppliance() {
        Optional<ApplianceInterface> applianceOpt = getFreeAppliance(this.house.getAllHouseholdItems());
        if (applianceOpt.isPresent()) {
            Appliance app = (Appliance) applianceOpt.get(); //changes to incorporate proxy, need review
            if (app instanceof Ventilation) {
                this.update(new Event("SHOWER_TIME", app.getRoom(), 10, EventType.SHOWERING, Optional.of(app)));
                return true;
            } else if (app instanceof CoffeeMachine) {
                this.update(new Event("COFFEE_TIME", app.getRoom(), 10, EventType.COFFEE_READY, Optional.of(app)));
                return true;
            }
        }
        return false;
    }
    private boolean drinkCoffee(Appliance coffeeMachine) {
//        if (coffeeMachine.isInUse()) {
//            System.out.println("    ...Dad CAN'T drink coffee, machine is busy.");
//            return false;
//        }
//        if (coffeeMachine.getUsageLifetime() <= 0) {
//            System.out.println("    ...Dad CAN'T drink coffee, machine is broken.");
//            return false;
//        }


//        coffeeMachine.setInUse(true);
//        coffeeMachine.updatePowerAndLifetimeUsage();
        coffeeMachine.use();
        System.out.println("    ...Dad is drinking coffee...");
//        coffeeMachine.setInUse(false); // Free the machine
        return true;
    }


    //TODO implement this using state pattern later
    //based on passed instance, call appropriate method on the current instance
    private boolean startSport(Optional<HouseholdItem> itemOpt){
        //if instance is free, use it else return false
        return true;
    };

}